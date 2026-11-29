package org.learningfromexperience.demo.boot.stock;

public class OutOfStockException extends RuntimeException {

    public OutOfStockException(String sku, int requested) {
        super("Out of stock: " + sku + " (requested " + requested + ")");
    }
}
