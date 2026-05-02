package com.example.dinereservereviewservice.repository;

import com.example.dinereservereviewservice.model.Review;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ReviewRepository extends JpaRepository<Review, UUID> {
  boolean existsByReservationId(UUID reservationId);

  Page<Review> findAllByRestaurantId(UUID restaurantId, Pageable pageable);
}
