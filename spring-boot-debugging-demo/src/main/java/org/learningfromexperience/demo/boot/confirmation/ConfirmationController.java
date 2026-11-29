package org.learningfromexperience.demo.boot.confirmation;

import org.learningfromexperience.demo.boot.orders.OrderView;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
public class ConfirmationController {

    private final ConfirmationService confirmationService;

    public ConfirmationController(ConfirmationService confirmationService) {
        this.confirmationService = confirmationService;
    }

    @PostMapping("/{orderId}/confirm")
    public OrderView confirm(@PathVariable String orderId) {
        return confirmationService.confirm(orderId);
    }
}
