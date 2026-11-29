package org.learningfromexperience.demo.boot.shipping;

import java.math.BigDecimal;

public record QuoteRequest(int quantity, BigDecimal unitPrice, int discountPercent) {
}
