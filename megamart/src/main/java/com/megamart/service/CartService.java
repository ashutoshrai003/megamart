package com.megamart.service;

import com.megamart.dto.CartDTO;

public interface CartService {

    CartDTO getCartByUserId(Long userId);

    CartDTO addToCart(Long userId, Long productId, Integer quantity);

    CartDTO updateCartItem(Long userId, Long productId, Integer quantity);

    CartDTO removeFromCart(Long userId, Long productId);

    void clearCart(Long userId);
}
