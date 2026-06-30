package com.megamart.service.Impl;

import com.megamart.entity.Product;
import com.megamart.entity.User;
import com.megamart.entity.Wishlist;
import com.megamart.exception.ProductNotFoundException;
import com.megamart.exception.UserNotFoundException;
import com.megamart.repository.ProductRepository;
import com.megamart.repository.UserRepository;
import com.megamart.repository.WishlistRepository;
import com.megamart.service.WishlistService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class WishlistServiceImpl
        implements WishlistService {

    private final WishlistRepository
            wishlistRepository;
    private final UserRepository userRepository;
    private final ProductRepository
            productRepository;

    @Override
    public Wishlist getWishlistByUserId(
            Long userId) {
        return wishlistRepository
                .findByUserId(userId)
                .orElseGet(() -> {
                    User user = userRepository
                            .findById(userId)
                            .orElseThrow(() ->
                                    new UserNotFoundException(
                                            "User not found!"));
                    Wishlist wishlist = new Wishlist();
                    wishlist.setUser(user);
                    wishlist.setProducts(
                            new ArrayList<>());
                    return wishlistRepository
                            .save(wishlist);
                });
    }

    @Override
    public Wishlist addToWishlist(Long userId,
                                  Long productId) {
        Wishlist wishlist =
                getWishlistByUserId(userId);

        Product product = productRepository
                .findById(productId)
                .orElseThrow(() ->
                        new ProductNotFoundException(
                                "Product not found!"));

        boolean exists = wishlist.getProducts()
                .stream()
                .anyMatch(p -> p.getId()
                        .equals(productId));

        if (!exists) {
            wishlist.getProducts().add(product);
            return wishlistRepository.save(wishlist);
        }
        return wishlist;
    }

    @Override
    public Wishlist removeFromWishlist(
            Long userId, Long productId) {
        Wishlist wishlist =
                getWishlistByUserId(userId);

        wishlist.getProducts().removeIf(
                p -> p.getId().equals(productId));

        return wishlistRepository.save(wishlist);
    }

    @Override
    public void clearWishlist(Long userId) {
        Wishlist wishlist =
                getWishlistByUserId(userId);
        wishlist.getProducts().clear();
        wishlistRepository.save(wishlist);
    }
}