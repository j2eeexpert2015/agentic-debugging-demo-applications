package org.learningfromexperience.demo.java.batch;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class BatchPricingService {

    private final DiscountPolicy discountPolicy = new DiscountPolicy();

    public Invoice price(CustomerOrder order) {
        BigDecimal rate = discountPolicy.rateFor(order.membershipTier());
        BigDecimal discount = order.merchandiseTotal().multiply(rate).setScale(2, RoundingMode.HALF_UP);
        BigDecimal payable = order.merchandiseTotal().subtract(discount);
        return new Invoice(order.customerId(), order.membershipTier(), order.merchandiseTotal(), discount, payable);
    }

    public record Invoice(String customerId, String membershipTier, BigDecimal merchandiseTotal,
                          BigDecimal discount, BigDecimal payable) {
    }
}
