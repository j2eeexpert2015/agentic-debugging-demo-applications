package org.learningfromexperience.demo.java.imports;

import java.math.BigDecimal;
import java.time.LocalDate;

public record Transaction(String transactionId, LocalDate bookingDate, BigDecimal amount) {
}
