package com.megamart.service.impl;

import com.megamart.dto.CartDTO;
import com.megamart.entity.Cart;
import com.megamart.entity.CartItem;
import com.megamart.entity.Product;
import com.megamart.entity.User;
import com.megamart.exception.ProductNotFoundException;
import com.megamart.exception.UserNotFoundException;
import com.megamart.repository.CartRepository;
import com.megamart.repository.ProductRepository;
import com.megamart.repository.UserRepository;
import com.megamart.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CartServiceImpl
        implements CartService {

    private final CartRepository
            cartRepository;
    private final UserRepository
            userRepository;
    private final ProductRepository
            productRepository;

    @Override
    public CartDTO getCartByUserId(
            Long userId) {
        Cart cart = cartRepository
                .findByUserId(userId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Cart not found!"));
        return mapToDTO(cart);
    }

    @Override
    public CartDTO addToCart(Long userId,
                             Long productId,
                             Integer quantity) {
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
        Cart cart = cartRepository
                .findByUserId(userId)
                .orElseGet(() -> {
                    Cart newCart = new Cart();
                    newCart.setUser(user);
                    newCart.setTotalPrice(0.0);
                    newCart.setCartItems(
                            new ArrayList<>());
                    return cartRepository
                            .save(newCart);
                });
        Optional<CartItem> existingItem =
                cart.getCartItems().stream()
                        .filter(item -> item.getProduct()
                                .getId().equals(productId))
                        .findFirst();
        if (existingItem.isPresent()) {
            existingItem.get().setQuantity(
                    existingItem.get()
                            .getQuantity() + quantity);
        } else {
            CartItem cartItem = new CartItem();
            cartItem.setCart(cart);
            cartItem.setProduct(product);
            cartItem.setQuantity(quantity);
            cartItem.setPrice(
                    product.getPrice());
            cart.getCartItems().add(cartItem);
        }
        updateTotalPrice(cart);
        return mapToDTO(
                cartRepository.save(cart));
    }

    @Override
    public CartDTO updateCartItem(
            Long userId,
            Long productId,
            Integer quantity) {
        Cart cart = cartRepository
                .findByUserId(userId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Cart not found!"));
        cart.getCartItems().stream()
                .filter(item -> item.getProduct()
                        .getId().equals(productId))
                .findFirst()
                .ifPresent(item ->
                        item.setQuantity(quantity));
        updateTotalPrice(cart);
        return mapToDTO(
                cartRepository.save(cart));
    }

    @Override
    public CartDTO removeFromCart(
            Long userId, Long productId) {
        Cart cart = cartRepository
                .findByUserId(userId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Cart not found!"));
        cart.getCartItems().removeIf(
                item -> item.getProduct()
                        .getId().equals(productId));
        updateTotalPrice(cart);
        return mapToDTO(
                cartRepository.save(cart));
    }

    @Override
    public void clearCart(Long userId) {
        Cart cart = cartRepository
                .findByUserId(userId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Cart not found!"));
        cart.getCartItems().clear();
        cart.setTotalPrice(0.0);
        cartRepository.save(cart);
    }

    private void updateTotalPrice(Cart cart) {
        Double total = cart.getCartItems()
                .stream()
                .mapToDouble(item ->
                        item.getPrice() *
                                item.getQuantity())
                .sum();
        cart.setTotalPrice(total);
    }

    private CartDTO mapToDTO(Cart cart) {
        CartDTO cartDTO = new CartDTO();
        cartDTO.setId(cart.getId());
        cartDTO.setUserId(
                cart.getUser().getId());
        cartDTO.setTotalPrice(
                cart.getTotalPrice());
        List<CartDTO.CartItemDTO> itemDTOs =
                cart.getCartItems().stream()
                        .map(item -> {
                            CartDTO.CartItemDTO dto =
                                    new CartDTO.CartItemDTO();
                            dto.setId(item.getId());
                            dto.setProductId(
                                    item.getProduct().getId());
                            dto.setProductName(
                                    item.getProduct().getName());
                            dto.setProductImage(
                                    item.getProduct()
                                            .getImageUrl());
                            dto.setPrice(item.getPrice());
                            dto.setQuantity(
                                    item.getQuantity());
                            return dto;
                        })
                        .collect(Collectors.toList());
        cartDTO.setCartItems(itemDTOs);
        return cartDTO;
    }
}