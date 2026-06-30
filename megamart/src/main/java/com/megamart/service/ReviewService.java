package com.megamart.service;

import com.megamart.entity.Review;
import java.util.List;

public interface ReviewService {

    Review createReview(Long userId,
                        Long productId, Review review);

    List<Review> getReviewsByProduct(
            Long productId);

    List<Review> getReviewsByUser(Long userId);

    void deleteReview(Long id);
}
