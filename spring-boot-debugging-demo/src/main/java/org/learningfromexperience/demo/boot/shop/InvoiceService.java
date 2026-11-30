package org.learningfromexperience.demo.boot.shop;

import org.springframework.stereotype.Service;

@Service
public class InvoiceService {

    private final ShopOrderService orderService;
    private final InvoiceBuilder invoiceBuilder;

    public InvoiceService(ShopOrderService orderService, InvoiceBuilder invoiceBuilder) {
        this.orderService = orderService;
        this.invoiceBuilder = invoiceBuilder;
    }

    public Invoice invoiceFor(String orderNumber) {
        ShopOrder order = orderService.findOrder(orderNumber);
        return invoiceBuilder.build(order);
    }
}
