package com.megamart.controller;

import com.megamart.entity.Review;
import com.megamart.payload.ApiResponse;
import com.megamart.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/review")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    @GetMapping("/{productId}")
    public ResponseEntity<ApiResponse> getReviews(
            @PathVariable Long productId) {
        return ResponseEntity.ok(
                new ApiResponse("Reviews fetched", true,
                        reviewService.getReviewsByProduct(productId)));
    }

    @PostMapping("/{userId}/{productId}")
    public ResponseEntity<ApiResponse> addReview(
            @PathVariable Long userId,
            @PathVariable Long productId,
            @RequestBody Review review) {
        return ResponseEntity.ok(
                new ApiResponse("Review added", true,
                        reviewService.createReview(userId, productId, review)));
    }

    @DeleteMapping("/{reviewId}")
    public ResponseEntity<ApiResponse> deleteReview(
            @PathVariable Long reviewId) {
        reviewService.deleteReview(reviewId);
        return ResponseEntity.ok(
                new ApiResponse("Review deleted", true, null));
    }
}