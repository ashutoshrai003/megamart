package com.megamart.controller;

import com.megamart.payload.ApiResponse;
import com.megamart.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse>
    getCart(
            @PathVariable Long userId) {
        return ResponseEntity.ok(
                new ApiResponse(
                        "Cart fetched successfully!",
                        true,
                        cartService
                                .getCartByUserId(userId)));
    }

    @PostMapping("/{userId}/add")
    public ResponseEntity<ApiResponse>
    addToCart(
            @PathVariable Long userId,
            @RequestParam Long productId,
            @RequestParam Integer quantity) {
        return ResponseEntity.ok(
                new ApiResponse(
                        "Product added to cart!",
                        true,
                        cartService.addToCart(
                                userId,
                                productId,
                                quantity)));
    }

    @PutMapping("/{userId}/update")
    public ResponseEntity<ApiResponse>
    updateCart(
            @PathVariable Long userId,
            @RequestParam Long productId,
            @RequestParam Integer quantity) {
        return ResponseEntity.ok(
                new ApiResponse(
                        "Cart updated successfully!",
                        true,
                        cartService.updateCartItem(
                                userId,
                                productId,
                                quantity)));
    }

    @DeleteMapping("/{userId}/remove")
    public ResponseEntity<ApiResponse>
    removeFromCart(
            @PathVariable Long userId,
            @RequestParam Long productId) {
        return ResponseEntity.ok(
                new ApiResponse(
                        "Product removed from cart!",
                        true,
                        cartService.removeFromCart(
                                userId,
                                productId)));
    }

    @DeleteMapping("/{userId}/clear")
    public ResponseEntity<ApiResponse>
    clearCart(
            @PathVariable Long userId) {
        cartService.clearCart(userId);
        return ResponseEntity.ok(
                new ApiResponse(
                        "Cart cleared successfully!",
                        true));
    }
}
