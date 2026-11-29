package org.learningfromexperience.demo.boot.api;

import org.learningfromexperience.demo.boot.service.FulfillmentService;

/** Legacy helper retained for source compatibility. The canonical REST endpoint
 * is registered by boot.fulfillment.FulfillmentController. */
public class FulfillmentController {
    private final FulfillmentService fulfillmentService;
    public FulfillmentController(FulfillmentService fulfillmentService) {
        this.fulfillmentService = fulfillmentService;
    }

    public FulfillmentReceipt validate(FulfillmentRequest request) {
        return fulfillmentService.validate(request);
    }
}
