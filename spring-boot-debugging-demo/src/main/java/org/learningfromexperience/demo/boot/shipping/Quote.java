package org.learningfromexperience.demo.boot.shipping;

import java.math.BigDecimal;

public record Quote(BigDecimal merchandiseSubtotal, BigDecimal discount, BigDecimal discountedSubtotal,
                    BigDecimal shippingCharge, BigDecimal total) {
}
