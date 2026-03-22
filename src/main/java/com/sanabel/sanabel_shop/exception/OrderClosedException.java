package com.sanabel.sanabel_shop.exception;

public class OrderClosedException extends RuntimeException {
    public OrderClosedException(String message) {
        super(message);
    }
}
