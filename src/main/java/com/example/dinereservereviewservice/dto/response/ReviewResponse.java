package com.example.dinereservereviewservice.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReviewResponse {

  private UUID id;
  private UUID userId;
  private UUID restaurantId;
  private UUID reservationId;
  private Integer rating;
  private String comment;
}
