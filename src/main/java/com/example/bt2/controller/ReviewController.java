package com.example.bt2.controller;

import com.example.bt2.dto.review.CreateReviewRequest;
import com.example.bt2.dto.review.ReviewResponse;
import com.example.bt2.service.ReviewService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    @PostMapping("/api/reviews")
    @PreAuthorize("hasAnyRole('USER', 'CUSTOMER')")
    @ResponseStatus(HttpStatus.CREATED)
    public ReviewResponse createReview(Authentication authentication, @Valid @RequestBody CreateReviewRequest request) {
        return reviewService.createReview(authentication.getName(), request);
    }

    @GetMapping("/api/products/{id}/reviews")
    public List<ReviewResponse> getProductReviews(@PathVariable Long id) {
        return reviewService.getProductReviews(id);
    }
}

