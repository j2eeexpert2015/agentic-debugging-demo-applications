package org.learningfromexperience.demo.java.batch;

import java.math.BigDecimal;

public class DiscountPolicy {

    private static final BigDecimal GOLD_RATE = new BigDecimal("0.15");
    private static final BigDecimal SILVER_RATE = new BigDecimal("0.10");
    private static final BigDecimal STANDARD_RATE = new BigDecimal("0.05");

    public BigDecimal rateFor(String membershipTier) {
        return switch (membershipTier) {
            case "GOLD" -> GOLD_RATE;
            case "SILVER" -> SILVER_RATE;
            default -> STANDARD_RATE;
        };
    }
}
