package com.megamart.service;

import com.megamart.entity.Wishlist;

public interface WishlistService {

    Wishlist getWishlistByUserId(Long userId);

    Wishlist addToWishlist(Long userId, Long productId);

    Wishlist removeFromWishlist(Long userId, Long productId);

    void clearWishlist(Long userId);
}