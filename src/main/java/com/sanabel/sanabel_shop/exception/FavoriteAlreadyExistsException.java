package com.sanabel.sanabel_shop.exception;

public class FavoriteAlreadyExistsException extends RuntimeException {

    public FavoriteAlreadyExistsException() {
        super();
    }

    public FavoriteAlreadyExistsException(String message) {
        super(message);
    }
}
