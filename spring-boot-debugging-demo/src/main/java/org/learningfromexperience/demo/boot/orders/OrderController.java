package org.learningfromexperience.demo.boot.orders;

import java.util.List;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class OrderController {

    private final OrderRepository orderRepository;

    public OrderController(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @GetMapping("/orders/{orderId}")
    @Transactional(readOnly = true)
    public OrderView order(@PathVariable String orderId) {
        CustomerOrder order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));
        return OrderView.from(order);
    }

    @GetMapping("/customers/{customerId}/orders")
    @Transactional(readOnly = true)
    public List<OrderView> ordersOfCustomer(@PathVariable String customerId) {
        return orderRepository.findByCustomerIdOrderByCreatedAt(customerId).stream()
                .map(OrderView::from)
                .toList();
    }
}
