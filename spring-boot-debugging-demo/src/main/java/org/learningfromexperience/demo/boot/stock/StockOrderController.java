package org.learningfromexperience.demo.boot.stock;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/stock-orders")
public class StockOrderController {

    private final StockOrderService stockOrderService;

    public StockOrderController(StockOrderService stockOrderService) {
        this.stockOrderService = stockOrderService;
    }

    @PostMapping
    public StockOrderReceipt reserve(@RequestBody StockOrderRequest request) {
        return stockOrderService.reserve(request);
    }
}
