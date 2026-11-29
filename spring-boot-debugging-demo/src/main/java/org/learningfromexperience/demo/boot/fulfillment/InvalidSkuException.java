package org.learningfromexperience.demo.boot.fulfillment;

public class InvalidSkuException extends RuntimeException {

    public InvalidSkuException(String message) {
        super(message);
    }
}
