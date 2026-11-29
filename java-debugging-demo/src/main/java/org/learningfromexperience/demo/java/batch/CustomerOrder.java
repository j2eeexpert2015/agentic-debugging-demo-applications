package org.learningfromexperience.demo.java.batch;

import java.math.BigDecimal;

public record CustomerOrder(String customerId, String membershipTier, BigDecimal merchandiseTotal) {
}
