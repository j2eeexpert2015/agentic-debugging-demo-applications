package org.learningfromexperience.demo.boot.shipping;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;

@Service
public class ShippingService {

    private static final BigDecimal FREE_SHIPPING_THRESHOLD = new BigDecimal("500.00");
    private static final BigDecimal STANDARD_CHARGE = new BigDecimal("50.00");
    private static final BigDecimal NO_CHARGE = new BigDecimal("0.00");

    public BigDecimal chargeFor(BigDecimal amount) {
        if (amount.compareTo(FREE_SHIPPING_THRESHOLD) >= 0) {
            return NO_CHARGE;
        }
        return STANDARD_CHARGE;
    }
}
