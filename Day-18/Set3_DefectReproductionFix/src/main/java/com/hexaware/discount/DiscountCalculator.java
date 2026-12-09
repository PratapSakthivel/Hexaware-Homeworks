package com.hexaware.discount;

public class DiscountCalculator {
    private static final double MAX_DISCOUNT_CAP = 0.30; // 30% cap

    // Fixed: prevents double-stacking coupon + loyalty beyond 30% cap
    public double calculateDiscountedPrice(double price, double couponPct, double loyaltyPct) {
        if (price < 0) throw new IllegalArgumentException("Price cannot be negative");
        double effectivePct = Math.min(Math.max(couponPct, loyaltyPct), MAX_DISCOUNT_CAP);
        return Math.round(price * (1.0 - effectivePct) * 100.0) / 100.0;
    }
}
