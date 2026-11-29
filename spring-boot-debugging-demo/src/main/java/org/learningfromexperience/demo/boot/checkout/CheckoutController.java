package org.learningfromexperience.demo.boot.checkout;

import org.learningfromexperience.demo.boot.orders.OrderView;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/checkout")
public class CheckoutController {

    private final CheckoutService checkoutService;

    public CheckoutController(CheckoutService checkoutService) {
        this.checkoutService = checkoutService;
    }

    @PostMapping
    public OrderView checkout(@RequestBody CheckoutRequest request) {
        return checkoutService.placeOrder(request);
    }
}
