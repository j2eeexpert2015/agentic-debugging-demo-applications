package org.learningfromexperience.demo.boot.stock;

import java.util.Locale;

import org.springframework.stereotype.Service;

@Service
public class StockOrderService {

    private final WarehouseClient warehouseClient;

    public StockOrderService(WarehouseClient warehouseClient) {
        this.warehouseClient = warehouseClient;
    }

    public StockOrderReceipt reserve(StockOrderRequest request) {
        if (request.sku() == null || request.sku().isBlank()) {
            throw new IllegalArgumentException("sku is required");
        }
        if (request.quantity() <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        String sku = request.sku().strip().toUpperCase(Locale.ROOT);
        WarehouseStock stock = warehouseClient.stockFor(sku);
        if (stock.available() < request.quantity()) {
            throw new OutOfStockException(sku, request.quantity());
        }
        return new StockOrderReceipt(sku, request.quantity(), "RESERVED");
    }
}
