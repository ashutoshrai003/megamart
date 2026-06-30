
package com.megamart.service.Impl;

import com.megamart.entity.Product;
import com.megamart.entity.Review;
import com.megamart.entity.User;
import com.megamart.exception.ProductNotFoundException;
import com.megamart.exception.UserNotFoundException;
import com.megamart.repository.ProductRepository;
import com.megamart.repository.ReviewRepository;
import com.megamart.repository.UserRepository;
import com.megamart.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewServiceImpl
        implements ReviewService {

    private final ReviewRepository
            reviewRepository;
    private final UserRepository userRepository;
    private final ProductRepository
            productRepository;

    @Override
    public Review createReview(Long userId,
                               Long productId, Review review) {

        User user = userRepository
                .findById(userId)
                .orElseThrow(() ->
                        new UserNotFoundException(
                                "User not found!"));

        Product product = productRepository
                .findById(productId)
                .orElseThrow(() ->
                        new ProductNotFoundException(
                                "Product not found!"));

        review.setUser(user);
        review.setProduct(product);

        Review saved =
                reviewRepository.save(review);

        updateProductRating(product);

        return saved;
    }

    @Override
    public List<Review> getReviewsByProduct(
            Long productId) {
        return reviewRepository
                .findByProductId(productId);
    }

    @Override
    public List<Review> getReviewsByUser(
            Long userId) {
        return reviewRepository
                .findByUserId(userId);
    }

    @Override
    public void deleteReview(Long id) {
        reviewRepository.deleteById(id);
    }

    private void updateProductRating(
            Product product) {
        List<Review> reviews = reviewRepository
                .findByProductId(product.getId());

        if (!reviews.isEmpty()) {
            Double avgRating = reviews.stream()
                    .mapToInt(Review::getRating)
                    .average()
                    .orElse(0.0);

            product.setRating(avgRating);
            product.setTotalReviews(
                    reviews.size());
            productRepository.save(product);
        }
    }
}