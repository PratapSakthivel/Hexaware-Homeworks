package com.hexaware.discount;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class DiscountCalculatorTest {
    private DiscountCalculator calc;

    @BeforeAll
    static void initSuite() { System.out.println("Initializing expensive test fixture once..."); }

    @AfterAll
    static void tearDownSuite() { System.out.println("Cleaning up suite fixture..."); }

    @BeforeEach
    void init() { calc = new DiscountCalculator(); }

    @Test
    void testCouponAndLoyaltyDoNotDoubleStack() {
        // 20% coupon + 15% loyalty should NOT give 35%; should apply max (20%)
        assertEquals(800.0, calc.calculateDiscountedPrice(1000.0, 0.20, 0.15));
    }

    @Test
    void testDiscountCapBoundary() {
        assertEquals(700.0, calc.calculateDiscountedPrice(1000.0, 0.50, 0.10));
    }

    @Test
    void testNegativePriceThrows() {
        assertThrows(IllegalArgumentException.class, () -> calc.calculateDiscountedPrice(-10.0, 0.10, 0.0));
    }
}
