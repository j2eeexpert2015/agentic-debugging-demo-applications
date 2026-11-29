package org.learningfromexperience.demo.boot.stock;

import java.time.Instant;

public record WarehouseStock(String sku, int available, Instant updatedAt) {

    public static WarehouseStock unavailable(String sku) {
        return new WarehouseStock(sku, 0, null);
    }
}
