package org.learningfromexperience.demo.boot.shop;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Component;

@Component
public class InvoiceBuilder {

    public Invoice build(ShopOrder order) {
        List<Invoice.Line> lines = order.getLines().stream()
                .map(line -> new Invoice.Line(line.getProduct().getName(), line.getQuantity(), line.getUnitPrice(),
                        line.getAmount()))
                .toList();
        BigDecimal total = lines.stream().map(Invoice.Line::amount).reduce(BigDecimal.ZERO, BigDecimal::add);
        return new Invoice("INV-" + order.getOrderNumber().substring(3), order.getOrderNumber(), order.getCustomerId(),
                lines, total);
    }
}
