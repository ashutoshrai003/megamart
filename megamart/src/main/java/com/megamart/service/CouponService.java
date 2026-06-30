package com.megamart.service;

import com.megamart.entity.Coupon;
import java.util.List;

public interface CouponService {

    Coupon createCoupon(Coupon coupon);

    Coupon getCouponByCode(String code);

    List<Coupon> getAllCoupons();

    Double applyCoupon(String code,
                       Double orderAmount);

    void deleteCoupon(Long id);
}
