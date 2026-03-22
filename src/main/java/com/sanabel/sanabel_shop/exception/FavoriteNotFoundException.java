package com.sanabel.sanabel_shop.exception;

public class FavoriteNotFoundException extends RuntimeException {

    public FavoriteNotFoundException(String message) {
        super(message);
    }

    public FavoriteNotFoundException(Long favoriteId) {
        super("Favorite not found with id: " + favoriteId);
    }
}