package com.megamart.service.Impl;

import com.megamart.entity.Coupon;
import com.megamart.exception.InvalidCouponException;
import com.megamart.repository.CouponRepository;
import com.megamart.service.CouponService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CouponServiceImpl
        implements CouponService {

    private final CouponRepository
            couponRepository;

    @Override
    public Coupon createCoupon(Coupon coupon) {
        return couponRepository.save(coupon);
    }

    @Override
    public Coupon getCouponByCode(String code) {
        return couponRepository
                .findByCode(code)
                .orElseThrow(() ->
                        new InvalidCouponException(
                                "Invalid coupon code: "
                                        + code));
    }

    @Override
    public List<Coupon> getAllCoupons() {
        return couponRepository.findAll();
    }

    @Override
    public Double applyCoupon(String code,
                              Double orderAmount) {

        Coupon coupon = getCouponByCode(code);

        if (!coupon.isActive()) {
            throw new InvalidCouponException(
                    "Coupon is not active!");
        }

        if (coupon.getExpiryDate() != null &&
                coupon.getExpiryDate()
                        .isBefore(LocalDateTime.now())) {
            throw new InvalidCouponException(
                    "Coupon has expired!");
        }

        if (orderAmount <
                coupon.getMinOrderAmount()) {
            throw new InvalidCouponException(
                    "Minimum order amount is: "
                            + coupon.getMinOrderAmount());
        }

        Double discount = orderAmount *
                coupon.getDiscountPercent() / 100;

        if (discount >
                coupon.getMaxDiscountAmount()) {
            discount = coupon.getMaxDiscountAmount();
        }

        return orderAmount - discount;
    }

    @Override
    public void deleteCoupon(Long id) {
        couponRepository.deleteById(id);
    }
}
