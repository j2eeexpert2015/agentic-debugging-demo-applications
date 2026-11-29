package org.learningfromexperience.demo.boot.shipping;

import java.math.BigDecimal;
import java.math.RoundingMode;

import org.springframework.stereotype.Service;

@Service
public class PricingService {

    public BigDecimal discountFor(BigDecimal subtotal, int discountPercent) {
        BigDecimal rate = BigDecimal.valueOf(discountPercent).movePointLeft(2);
        return subtotal.multiply(rate).setScale(2, RoundingMode.HALF_UP);
    }
}
