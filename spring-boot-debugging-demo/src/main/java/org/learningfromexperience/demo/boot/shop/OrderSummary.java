package org.learningfromexperience.demo.boot.shop;

import java.math.BigDecimal;
import java.time.Instant;

public record OrderSummary(String orderNumber, Instant placedAt, String status, int items, BigDecimal total) {
}
