package org.learningfromexperience.demo.boot.shop;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderHistoryService {

    private final ShopOrderRepository orderRepository;

    public OrderHistoryService(ShopOrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Transactional(readOnly = true)
    public List<OrderSummary> history(String customerId) {
        List<ShopOrder> orders = orderRepository.findByCustomerIdOrderByCreatedAtDesc(customerId);
        return orders.stream().map(this::summarize).toList();
    }

    private OrderSummary summarize(ShopOrder order) {
        int items = order.getLines().stream().mapToInt(OrderLine::getQuantity).sum();
        return new OrderSummary(order.getOrderNumber(), order.getCreatedAt(), order.getStatus(), items,
                order.getTotal());
    }
}
