package com.example.dinereservereviewservice.mapper;

import com.example.dinereservereviewservice.dto.request.ReviewRequest;
import com.example.dinereservereviewservice.dto.response.ReviewResponse;
import com.example.dinereservereviewservice.model.Review;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ReviewMapper {

  @Mapping(target = "id", ignore = true)
  Review toEntity(ReviewRequest request);

  ReviewResponse toDto(Review review);
}
