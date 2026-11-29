package org.learningfromexperience.demo.boot.shipping;

import java.math.BigDecimal;
import java.math.RoundingMode;

import org.springframework.stereotype.Service;

@Service
public class QuoteService {

    private final PricingService pricingService;
    private final ShippingService shippingService;

    public QuoteService(PricingService pricingService, ShippingService shippingService) {
        this.pricingService = pricingService;
        this.shippingService = shippingService;
    }

    public Quote quote(QuoteRequest request) {
        validate(request);
        BigDecimal merchandiseSubtotal = request.unitPrice()
                .multiply(BigDecimal.valueOf(request.quantity()))
                .setScale(2, RoundingMode.HALF_UP);
        BigDecimal discount = pricingService.discountFor(merchandiseSubtotal, request.discountPercent());
        BigDecimal discountedSubtotal = merchandiseSubtotal.subtract(discount);
        BigDecimal shippingCharge = shippingService.chargeFor(discountedSubtotal);
        BigDecimal total = discountedSubtotal.add(shippingCharge);
        return new Quote(merchandiseSubtotal, discount, discountedSubtotal, shippingCharge, total);
    }

    private void validate(QuoteRequest request) {
        if (request.quantity() <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        if (request.unitPrice() == null || request.unitPrice().signum() < 0) {
            throw new IllegalArgumentException("Unit price must not be negative");
        }
        if (request.discountPercent() < 0 || request.discountPercent() > 100) {
            throw new IllegalArgumentException("Discount must be between 0 and 100 percent");
        }
    }
}
