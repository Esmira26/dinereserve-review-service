package com.example.dinereservereviewservice.service;

import com.example.dinereservereviewservice.client.ReservationClient;
import com.example.dinereservereviewservice.dto.request.ReviewRequest;
import com.example.dinereservereviewservice.dto.response.ReviewResponse;
import com.example.dinereservereviewservice.mapper.ReviewMapper;
import com.example.dinereservereviewservice.model.Review;
import com.example.dinereservereviewservice.model.ReviewCreatedEvent;
import com.example.dinereservereviewservice.repository.ReviewRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class ReviewService {

  private final ReviewRepository reviewRepository;
  private final ReservationClient reservationClient;
  private final ReviewMapper reviewMapper;

  private final KafkaTemplate<String, ReviewCreatedEvent> kafkaTemplate;

  @Transactional
  @CircuitBreaker(name = "reservationServiceCB", fallbackMethod = "fallbackCreateReview")
  public ReviewResponse createReview(ReviewRequest request) {

    if (reviewRepository.existsByReservationId(request.getReservationId())) {
      throw new RuntimeException("Bu rezervasiya üçün artıq rəy yazmısınız.");
    }

    boolean isValid = reservationClient.verifyCompletedReservation(
        request.getReservationId(),
        request.getUserId(),
        request.getRestaurantId()
    );

    if (!isValid) {
      throw new RuntimeException("Rəy yazmaq üçün bu restoranda tamamlanmış rezervasiyanız olmalıdır!");
    }

    Review review = reviewMapper.toEntity(request);
    Review savedReview = reviewRepository.save(review);

    ReviewCreatedEvent event = new ReviewCreatedEvent(
        savedReview.getRestaurantId(),
        savedReview.getRating()
    );

    kafkaTemplate.send("restaurant-rating-topic", event);

    return reviewMapper.toDto(savedReview);
  }

  public ReviewResponse fallbackCreateReview(ReviewRequest request, Throwable throwable) {
    log.error("Reservation-Service ilə əlaqə qurula bilmədi. Səbəb: {}", throwable.getMessage());

    throw new RuntimeException("Hazırda rezervasiya yoxlanışı mümkün deyil (Sistemdə texniki işlər gedir). Zəhmət olmasa bir az sonra yenidən cəhd edin.");
  }

  @Transactional(readOnly = true)
  public Page<ReviewResponse> getReviewsByRestaurant(UUID restaurantId, int page, int size) {

    log.info("Restoran üçün rəylər çəkilir. Restoran ID: {}, Səhifə: {}, Ölçü: {}", restaurantId, page, size);

    Pageable pageable = PageRequest.of(page, size, Sort.by("rating").descending());

    Page<Review> reviewsPage = reviewRepository.findAllByRestaurantId(restaurantId, pageable);

    return reviewsPage.map(reviewMapper::toDto);
  }
}
