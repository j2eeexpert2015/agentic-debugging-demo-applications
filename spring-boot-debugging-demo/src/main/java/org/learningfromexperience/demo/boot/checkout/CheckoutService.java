package org.learningfromexperience.demo.boot.checkout;

import java.util.Optional;
import java.util.UUID;

import org.learningfromexperience.demo.boot.orders.CustomerOrder;
import org.learningfromexperience.demo.boot.orders.OrderRepository;
import org.learningfromexperience.demo.boot.orders.OrderView;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CheckoutService {

    private final OrderRepository orderRepository;
    private final PaymentGateway paymentGateway;

    public CheckoutService(OrderRepository orderRepository, PaymentGateway paymentGateway) {
        this.orderRepository = orderRepository;
        this.paymentGateway = paymentGateway;
    }

    @Transactional
    public OrderView placeOrder(CheckoutRequest request) {
        validate(request);
        Optional<CustomerOrder> existing = orderRepository.findFirstByRequestKey(request.requestKey());
        if (existing.isPresent()) {
            return OrderView.from(existing.get());
        }
        paymentGateway.authorize(request.customerId());
        String orderId = "WEB-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        CustomerOrder order = new CustomerOrder(orderId, request.customerId(), request.requestKey());
        orderRepository.save(order);
        return OrderView.from(order);
    }

    private void validate(CheckoutRequest request) {
        if (request.customerId() == null || request.customerId().isBlank()) {
            throw new IllegalArgumentException("customerId is required");
        }
        if (request.requestKey() == null || request.requestKey().isBlank()) {
            throw new IllegalArgumentException("requestKey is required");
        }
    }
}
