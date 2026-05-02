package com.example.dinereservereviewservice.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "reviews")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Review extends BaseEntity{

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @Column(nullable = false)
  private UUID userId;

  @Column(nullable = false)
  private UUID restaurantId;

  @Column(nullable = false, unique = true)
  private UUID reservationId;

  @Column(nullable = false)
  private Integer rating;

  @Column(length = 500)
  private String comment;

}
