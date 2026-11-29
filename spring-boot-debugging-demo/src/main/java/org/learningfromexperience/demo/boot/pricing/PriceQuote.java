package org.learningfromexperience.demo.boot.pricing;

import java.math.BigDecimal;

public record PriceQuote(String productCode, String region, BigDecimal price) {
}
