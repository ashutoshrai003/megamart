package com.megamart.controller;

import com.megamart.entity.OrderStatus;
import com.megamart.payload.ApiResponse;
import com.megamart.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/{userId}")
    public ResponseEntity<ApiResponse>
    createOrder(
            @PathVariable Long userId,
            @RequestParam String shippingAddress,
            @RequestParam String paymentMethod) {
        return new ResponseEntity<>(
                new ApiResponse(
                        "Order created successfully!",
                        true,
                        orderService.createOrder(
                                userId,
                                shippingAddress,
                                paymentMethod)),
                HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse>
    getOrderById(
            @PathVariable Long id) {
        return ResponseEntity.ok(
                new ApiResponse(
                        "Order fetched successfully!",
                        true,
                        orderService.getOrderById(id)));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<ApiResponse>
    getOrdersByUser(
            @PathVariable Long userId) {
        return ResponseEntity.ok(
                new ApiResponse(
                        "Orders fetched successfully!",
                        true,
                        orderService
                                .getOrdersByUserId(userId)));
    }

    @GetMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<ApiResponse>
    getAllOrders() {
        return ResponseEntity.ok(
                new ApiResponse(
                        "Orders fetched successfully!",
                        true,
                        orderService.getAllOrders()));
    }

    @PutMapping("/{id}/status")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<ApiResponse>
    updateOrderStatus(
            @PathVariable Long id,
            @RequestParam OrderStatus status) {
        return ResponseEntity.ok(
                new ApiResponse(
                        "Order status updated!",
                        true,
                        orderService
                                .updateOrderStatus(id, status)));
    }

    @PutMapping("/{id}/cancel")
    public ResponseEntity<ApiResponse>
    cancelOrder(
            @PathVariable Long id) {
        orderService.cancelOrder(id);
        return ResponseEntity.ok(
                new ApiResponse(
                        "Order cancelled successfully!",
                        true));
    }
}
