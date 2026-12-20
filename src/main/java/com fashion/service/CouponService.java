package com.fashion.service;

import com.fashion.model.*;
import java.util.*;

public class CouponService {
    private Map<String, Coupon> coupons = new HashMap<>();

    public void addCoupon(String code, double discountPercent, boolean valid) {
        coupons.put(code, new Coupon(code, discountPercent, valid));
    }

    public double applyCoupon(String code, double total) {
        if (!coupons.containsKey(code)) {
            throw new IllegalArgumentException("Coupon not found");
        }
        Coupon coupon = coupons.get(code);
        if (!coupon.isValid()) {
            throw new IllegalArgumentException("Coupon is invalid");
        }
        if (total <= 0) {
            throw new IllegalArgumentException("Total must be positive");
        }
        return total * (1 - coupon.getDiscountPercent() / 100.0);
    }
}