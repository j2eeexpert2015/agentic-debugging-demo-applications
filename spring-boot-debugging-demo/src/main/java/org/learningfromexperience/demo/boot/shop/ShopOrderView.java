package org.learningfromexperience.demo.boot.shop;

import java.math.BigDecimal;
import java.util.List;

public record ShopOrderView(String orderNumber, String customerId, String status, List<Line> lines, BigDecimal total) {

    public record Line(String sku, String product, int quantity, BigDecimal unitPrice, BigDecimal amount) {
    }

    public static ShopOrderView from(ShopOrder order) {
        List<Line> lines = order.getLines().stream()
                .map(line -> new Line(line.getProduct().getSku(), line.getProduct().getName(), line.getQuantity(),
                        line.getUnitPrice(), line.getAmount()))
                .toList();
        return new ShopOrderView(order.getOrderNumber(), order.getCustomerId(), order.getStatus(), lines,
                order.getTotal());
    }
}
