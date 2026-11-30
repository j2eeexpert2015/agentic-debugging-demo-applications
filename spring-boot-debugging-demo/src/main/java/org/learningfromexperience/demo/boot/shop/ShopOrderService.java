package org.learningfromexperience.demo.boot.shop;

import java.util.List;

import org.learningfromexperience.demo.boot.orders.OrderNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ShopOrderService {

    private final ShopOrderRepository orderRepository;

    public ShopOrderService(ShopOrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Transactional(readOnly = true)
    public ShopOrder findOrder(String orderNumber) {
        return orderRepository.findByOrderNumber(orderNumber)
                .orElseThrow(() -> new OrderNotFoundException(orderNumber));
    }

    @Transactional(readOnly = true)
    public ShopOrderView details(String orderNumber) {
        return ShopOrderView.from(findOrder(orderNumber));
    }

    @Transactional(readOnly = true)
    public List<ShopOrderView> ordersOf(String customerId) {
        return orderRepository.findByCustomerIdOrderByCreatedAtDesc(customerId).stream()
                .map(ShopOrderView::from)
                .toList();
    }
}
