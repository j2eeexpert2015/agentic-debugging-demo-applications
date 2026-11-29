package org.learningfromexperience.demo.boot.stock;

public class InvalidWarehouseResponseException extends RuntimeException {

    public InvalidWarehouseResponseException(String message, Throwable cause) {
        super(message, cause);
    }
}
