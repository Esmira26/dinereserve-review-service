package com.example.dinereservereviewservice.controller;

import com.example.dinereservereviewservice.dto.request.ReviewRequest;
import com.example.dinereservereviewservice.dto.response.ReviewResponse;
import com.example.dinereservereviewservice.service.ReviewService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
public class ReviewController {

  private final ReviewService reviewService;

  @PostMapping
  public ResponseEntity<ReviewResponse> createReview(@RequestBody ReviewRequest request) {
    log.info("Yeni rəy sorğusu daxil oldu: Restoran ID: {}, User ID: {}",
        request.getRestaurantId(), request.getUserId());

    ReviewResponse response = reviewService.createReview(request);

    return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }

  @GetMapping("/restaurant/{restaurantId}")
  public ResponseEntity<Page<ReviewResponse>> getRestaurantReviews(
      @PathVariable UUID restaurantId,
      @RequestParam(defaultValue = "0") int page,
      @RequestParam(defaultValue = "10") int size
  ) {
    Page<ReviewResponse> response = reviewService.getReviewsByRestaurant(restaurantId, page, size);
    return ResponseEntity.ok(response);
  }
}
