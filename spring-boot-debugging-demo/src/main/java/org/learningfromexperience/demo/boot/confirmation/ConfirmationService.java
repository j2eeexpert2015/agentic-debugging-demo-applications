package org.learningfromexperience.demo.boot.confirmation;

import org.learningfromexperience.demo.boot.orders.CustomerOrder;
import org.learningfromexperience.demo.boot.orders.OrderNotFoundException;
import org.learningfromexperience.demo.boot.orders.OrderRepository;
import org.learningfromexperience.demo.boot.orders.OrderView;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ConfirmationService {

    private static final Logger log = LoggerFactory.getLogger(ConfirmationService.class);

    private final OrderRepository orderRepository;
    private final AuditService auditService;

    public ConfirmationService(OrderRepository orderRepository, AuditService auditService) {
        this.orderRepository = orderRepository;
        this.auditService = auditService;
    }

    @Transactional
    public OrderView confirm(String orderId) {
        CustomerOrder order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));
        order.confirm();
        try {
            auditService.recordConfirmation(order.getId());
        } catch (AuditUnavailableException error) {
            log.warn("Audit entry not written for order {}", orderId);
        }
        return OrderView.from(order);
    }
}
