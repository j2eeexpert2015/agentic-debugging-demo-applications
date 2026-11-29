package org.learningfromexperience.demo.boot.fulfillment;

import org.springframework.stereotype.Service;

@Service
public class FulfillmentService {

    private final SkuNormalizer skuNormalizer;
    private final SkuValidator skuValidator;

    public FulfillmentService(SkuNormalizer skuNormalizer, SkuValidator skuValidator) {
        this.skuNormalizer = skuNormalizer;
        this.skuValidator = skuValidator;
    }

    public FulfillmentReceipt validate(FulfillmentRequest request) {
        if (request.quantity() <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        String sku = skuNormalizer.normalize(request.sku());
        skuValidator.validate(sku);
        return new FulfillmentReceipt(sku, request.quantity(), "ACCEPTED");
    }
}
