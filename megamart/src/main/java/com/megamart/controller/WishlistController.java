package com.megamart.controller;

import com.megamart.payload.ApiResponse;
import com.megamart.service.WishlistService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/wishlist")
@RequiredArgsConstructor
public class WishlistController {

    private final WishlistService
            wishlistService;

    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse>
    getWishlist(
            @PathVariable Long userId) {
        return ResponseEntity.ok(
                new ApiResponse(
                        "Wishlist fetched successfully!",
                        true,
                        wishlistService
                                .getWishlistByUserId(
                                        userId)));
    }

    @PostMapping("/{userId}/add")
    public ResponseEntity<ApiResponse>
    addToWishlist(
            @PathVariable Long userId,
            @RequestParam Long productId) {
        return ResponseEntity.ok(
                new ApiResponse(
                        "Added to wishlist!",
                        true,
                        wishlistService.addToWishlist(
                                userId, productId)));
    }

    @DeleteMapping("/{userId}/remove")
    public ResponseEntity<ApiResponse>
    removeFromWishlist(
            @PathVariable Long userId,
            @RequestParam Long productId) {
        return ResponseEntity.ok(
                new ApiResponse(
                        "Removed from wishlist!",
                        true,
                        wishlistService
                                .removeFromWishlist(
                                        userId, productId)));
    }

    @DeleteMapping("/{userId}/clear")
    public ResponseEntity<ApiResponse>
    clearWishlist(
            @PathVariable Long userId) {
        wishlistService.clearWishlist(userId);
        return ResponseEntity.ok(
                new ApiResponse(
                        "Wishlist cleared!",
                        true));
    }
}