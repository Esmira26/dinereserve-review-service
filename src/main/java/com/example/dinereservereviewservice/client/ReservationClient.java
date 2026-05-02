package com.example.dinereservereviewservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.UUID;

@FeignClient(name = "dinereserve-restaurant-service")
public interface ReservationClient {

  @GetMapping("/api/reservations/verify-completion")
  boolean verifyCompletedReservation(
      @RequestParam("reservationId") UUID reservationId,
      @RequestParam("userId") UUID userId,
      @RequestParam("restaurantId") UUID restaurantId
  );

}
