package org.learningfromexperience.demo.boot.shop;

import java.util.List;

public record PlaceOrderRequest(String customerId, List<Item> items) {

    public record Item(String sku, int quantity) {
    }
}
