package org.learningfromexperience.demo.boot.web;

import java.util.Map;

import org.learningfromexperience.demo.boot.fulfillment.InvalidSkuException;
import org.learningfromexperience.demo.boot.orders.OrderNotFoundException;
import org.learningfromexperience.demo.boot.stock.OutOfStockException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.TransactionException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApiErrorHandler {

    @ExceptionHandler({ IllegalArgumentException.class, InvalidSkuException.class })
    public ResponseEntity<Map<String, String>> badRequest(RuntimeException error) {
        return error(HttpStatus.BAD_REQUEST, error.getMessage());
    }

    @ExceptionHandler(OrderNotFoundException.class)
    public ResponseEntity<Map<String, String>> notFound(OrderNotFoundException error) {
        return error(HttpStatus.NOT_FOUND, error.getMessage());
    }

    @ExceptionHandler(OutOfStockException.class)
    public ResponseEntity<Map<String, String>> conflict(OutOfStockException error) {
        return error(HttpStatus.CONFLICT, error.getMessage());
    }

    @ExceptionHandler(TransactionException.class)
    public ResponseEntity<Map<String, String>> transactionFailed(TransactionException error) {
        return error(HttpStatus.INTERNAL_SERVER_ERROR, "The request could not be completed");
    }

    private ResponseEntity<Map<String, String>> error(HttpStatus status, String message) {
        return ResponseEntity.status(status).body(Map.of("error", message));
    }
}
