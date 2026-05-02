package com.example.dinereservereviewservice.model;

import java.util.UUID;

public record ReviewCreatedEvent(
    UUID restaurantId,
    Integer rating
) {}
