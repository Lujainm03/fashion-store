package com.fashion.model;

public class Coupon {
    private String code;
    private double discountPercent; // e.g. 20 = 20%
    private boolean valid;

    public Coupon(String code, double discountPercent, boolean valid) {
        this.code = code;
        this.discountPercent = discountPercent;
        this.valid = valid;
    }

    public String getCode() { return code; }
    public double getDiscountPercent() { return discountPercent; }
    public boolean isValid() { return valid; }
    public void setValid(boolean valid) { this.valid = valid; }
}