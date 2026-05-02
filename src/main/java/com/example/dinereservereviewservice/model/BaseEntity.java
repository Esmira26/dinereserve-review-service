package com.example.dinereservereviewservice.model;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import lombok.Data;

import java.time.LocalDateTime;

@MappedSuperclass
@Data
public abstract class BaseEntity {

  @Column(nullable = false, updatable = false)
  protected LocalDateTime createdAt;

  @Column(nullable = false)
  protected LocalDateTime modifiedAt;

  @PrePersist
  void onCreate() {
    createdAt = modifiedAt = LocalDateTime.now();
  }

  @PreUpdate
  void onUpdate() {
    modifiedAt = LocalDateTime.now();
  }
}
