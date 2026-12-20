package com.fashion;

import com.fashion.service.CouponService;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class CouponServiceTest {
    private CouponService couponService;

    @BeforeEach
    void setUp() {
        couponService = new CouponService();
        couponService.addCoupon("SAVE20", 20, true);
        couponService.addCoupon("OLD", 10, false);
    }

    @Test
    void testApplyValidCoupon() {
        double result = couponService.applyCoupon("SAVE20", 200.0);
        assertEquals(160.0, result);
    }

    @Test
    void testApplyInvalidCoupon() {
        assertThrows(IllegalArgumentException.class,
            () -> couponService.applyCoupon("OLD", 200.0));
    }

    @Test
    void testApplyNonExistentCoupon() {
        assertThrows(IllegalArgumentException.class,
            () -> couponService.applyCoupon("FAKE", 200.0));
    }
}