package com.example.dinereservereviewservice.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReviewRequest {

  @NotNull
  private UUID userId;

  @NotNull
  private UUID restaurantId;

  @NotNull
  private UUID reservationId;

  private Integer rating;

  @Size(min = 3, max = 150)
  private String comment;
}
