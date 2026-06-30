package com.megamart.controller;

import com.megamart.entity.Coupon;
import com.megamart.payload.ApiResponse;
import com.megamart.service.CouponService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/coupons")
@RequiredArgsConstructor
public class CouponController {

    private final CouponService couponService;

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<ApiResponse>
    createCoupon(
            @RequestBody Coupon coupon) {
        return new ResponseEntity<>(
                new ApiResponse(
                        "Coupon created successfully!",
                        true,
                        couponService
                                .createCoupon(coupon)),
                HttpStatus.CREATED);
    }

    @GetMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<ApiResponse>
    getAllCoupons() {
        return ResponseEntity.ok(
                new ApiResponse(
                        "Coupons fetched successfully!",
                        true,
                        couponService.getAllCoupons()));
    }

    @GetMapping("/{code}")
    public ResponseEntity<ApiResponse>
    getCouponByCode(
            @PathVariable String code) {
        return ResponseEntity.ok(
                new ApiResponse(
                        "Coupon fetched successfully!",
                        true,
                        couponService
                                .getCouponByCode(code)));
    }

    @PostMapping("/apply")
    public ResponseEntity<ApiResponse>
    applyCoupon(
            @RequestParam String code,
            @RequestParam Double orderAmount) {
        return ResponseEntity.ok(
                new ApiResponse(
                        "Coupon applied successfully!",
                        true,
                        couponService.applyCoupon(
                                code, orderAmount)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<ApiResponse>
    deleteCoupon(
            @PathVariable Long id) {
        couponService.deleteCoupon(id);
        return ResponseEntity.ok(
                new ApiResponse(
                        "Coupon deleted successfully!",
                        true));
    }
}
