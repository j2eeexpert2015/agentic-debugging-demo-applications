package org.learningfromexperience.demo.boot.shop;

import java.math.BigDecimal;
import java.util.List;

public record Invoice(String invoiceNumber, String orderNumber, String customerId, List<Line> lines, BigDecimal total) {

    public record Line(String description, int quantity, BigDecimal unitPrice, BigDecimal amount) {
    }
}
