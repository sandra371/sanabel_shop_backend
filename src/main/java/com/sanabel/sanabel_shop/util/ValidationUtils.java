package com.sanabel.sanabel_shop.util;

import com.sanabel.sanabel_shop.exception.BadRequestException;
import org.apache.commons.validator.routines.EmailValidator;


public class ValidationUtils {

    private ValidationUtils() {}

    public static void validateNotBlank(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new BadRequestException(fieldName + " cannot be blank");
        }
    }

    public static void validateId(Long id, String fieldName) {
        if (id == null || id <= 0) {
            throw new BadRequestException(fieldName + " must be a positive number");
        }
    }

    public static void validateQuantity(int quantity, int stockAvailable) {
        if (quantity <= 0) {
            throw new BadRequestException("Quantity must be greater than zero");
        }
        if (quantity > stockAvailable) {
            throw new BadRequestException("Quantity cannot exceed available stock: " + stockAvailable);
        }
    }

    public static void validateEmail(String email) {

        if (email == null || email.isBlank()) {
            throw new BadRequestException("Email cannot be empty");
        }

        EmailValidator validator = EmailValidator.getInstance();

        if (!validator.isValid(email)) {
            throw new BadRequestException("Invalid email");
        }
    }

    public static String requireTrimmed(String value, String fieldName) {
        validateNotBlank(value, fieldName);
        return value.trim();
    }

    public static boolean isNotBlank(String value) {
        return value != null && !value.trim().isEmpty();
    }
}