package org.learningfromexperience.demo.boot.shop;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.Instant;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

/** Fixed shop data, written at start-up and by Reset demo data (called from DemoDataService). */
@Component
public class ShopDemoData {

    private final ProductRepository productRepository;
    private final ShopOrderRepository orderRepository;
    private final OrderLineRepository lineRepository;

    public ShopDemoData(ProductRepository productRepository, ShopOrderRepository orderRepository,
            OrderLineRepository lineRepository) {
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
        this.lineRepository = lineRepository;
    }

    @Transactional
    public void reset() {
        lineRepository.deleteAllInBatch();
        orderRepository.deleteAllInBatch();
        productRepository.deleteAllInBatch();

        // save() returns the managed copy (assigned ids are merged), which the order lines below must reference
        Product keyboard = productRepository.save(new Product("KB-100", "Mechanical keyboard", new BigDecimal("89.00"), 25));
        Product mouse = productRepository.save(new Product("MS-200", "Wireless mouse", new BigDecimal("39.00"), 2));
        Product monitor = productRepository.save(new Product("MN-300", "27-inch monitor", new BigDecimal("249.00"), 10));
        Product hub = productRepository.save(new Product("HD-400", "USB-C hub", new BigDecimal("45.00"), 50));

        Instant now = Instant.now();

        // Invoice scenario: one order with three lines.
        ShopOrder invoiceOrder = new ShopOrder("SO-5001", "CUST-800", now.minus(Duration.ofDays(2)));
        invoiceOrder.addLine(keyboard, 1);
        invoiceOrder.addLine(monitor, 2);
        invoiceOrder.addLine(hub, 1);
        orderRepository.save(invoiceOrder);

        // Order history scenario: a regular customer with 40 orders of two lines each.
        for (int i = 1; i <= 40; i++) {
            ShopOrder order = new ShopOrder(String.format("SO-%d", 6000 + i), "CUST-900",
                    now.minus(Duration.ofDays(i * 3L)));
            order.addLine(hub, 1);
            order.addLine(i % 2 == 0 ? keyboard : mouse, 1);
            orderRepository.save(order);
        }
    }
}
