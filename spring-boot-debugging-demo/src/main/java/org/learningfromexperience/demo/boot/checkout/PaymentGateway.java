package org.learningfromexperience.demo.boot.checkout;

import org.springframework.stereotype.Component;

@Component
public class PaymentGateway {

    private static final long RESPONSE_TIME_MILLIS = 500;

    public void authorize(String customerId) {
        // Stands in for a call to an external payment provider.
        try {
            Thread.sleep(RESPONSE_TIME_MILLIS);
        } catch (InterruptedException error) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Payment authorization interrupted", error);
        }
    }
}
