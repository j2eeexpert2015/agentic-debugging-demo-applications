package org.learningfromexperience.demo.boot.shop;

import java.time.Instant;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderPlacementService {

    private final ShopOrderRepository orderRepository;
    private final ProductRepository productRepository;

    public OrderPlacementService(ShopOrderRepository orderRepository, ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }

    public ShopOrderView placeOrder(PlaceOrderRequest request) {
        validate(request);
        return saveOrderAndReserveStock(request);
    }

    @Transactional
    public ShopOrderView saveOrderAndReserveStock(PlaceOrderRequest request) {
        ShopOrder order = new ShopOrder(nextOrderNumber(), request.customerId(), Instant.now());
        for (PlaceOrderRequest.Item item : request.items()) {
            Product product = productRepository.findById(item.sku())
                    .orElseThrow(() -> new IllegalArgumentException("Unknown product: " + item.sku()));
            order.addLine(product, item.quantity());
        }
        orderRepository.save(order);
        for (OrderLine line : order.getLines()) {
            Product product = line.getProduct();
            product.reserve(line.getQuantity());
            productRepository.save(product);
        }
        return ShopOrderView.from(order);
    }

    private void validate(PlaceOrderRequest request) {
        if (request.customerId() == null || request.customerId().isBlank()) {
            throw new IllegalArgumentException("customerId is required");
        }
        if (request.items() == null || request.items().isEmpty()) {
            throw new IllegalArgumentException("An order needs at least one item");
        }
        for (PlaceOrderRequest.Item item : request.items()) {
            if (item.quantity() <= 0) {
                throw new IllegalArgumentException("Quantity must be positive for " + item.sku());
            }
        }
    }

    private static String nextOrderNumber() {
        return "SO-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
    }
}
