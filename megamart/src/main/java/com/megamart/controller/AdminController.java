package com.megamart.controller;

import com.megamart.entity.OrderStatus;
import com.megamart.payload.ApiResponse;
import com.megamart.service.CouponService;
import com.megamart.service.OrderService;
import com.megamart.service.ProductService;
import com.megamart.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@PreAuthorize("hasAuthority('ROLE_ADMIN')")
public class AdminController {

    private final UserService userService;
    private final OrderService orderService;
    private final ProductService productService;
    private final CouponService couponService;

    @GetMapping("/users")
    public ResponseEntity<ApiResponse>
    getAllUsers() {
        return ResponseEntity.ok(
                new ApiResponse(
                        "Users fetched successfully!",
                        true,
                        userService.getAllUsers()));
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<ApiResponse>
    deleteUser(
            @PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok(
                new ApiResponse(
                        "User deleted successfully!",
                        true));
    }

    @GetMapping("/orders")
    public ResponseEntity<ApiResponse>
    getAllOrders() {
        return ResponseEntity.ok(
                new ApiResponse(
                        "Orders fetched successfully!",
                        true,
                        orderService.getAllOrders()));
    }

    @PutMapping("/orders/{id}/status")
    public ResponseEntity<ApiResponse>
    updateOrderStatus(
            @PathVariable Long id,
            @RequestParam OrderStatus status) {
        return ResponseEntity.ok(
                new ApiResponse(
                        "Order status updated!",
                        true,
                        orderService.updateOrderStatus(
                                id, status)));
    }

    @GetMapping("/products")
    public ResponseEntity<ApiResponse>
    getAllProducts() {
        return ResponseEntity.ok(
                new ApiResponse(
                        "Products fetched successfully!",
                        true,
                        productService.getAllProducts()));
    }

    @DeleteMapping("/products/{id}")
    public ResponseEntity<ApiResponse>
    deleteProduct(
            @PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.ok(
                new ApiResponse(
                        "Product deleted successfully!",
                        true));
    }

    @GetMapping("/coupons")
    public ResponseEntity<ApiResponse>
    getAllCoupons() {
        return ResponseEntity.ok(
                new ApiResponse(
                        "Coupons fetched successfully!",
                        true,
                        couponService.getAllCoupons()));
    }
}