package com.airtribe.learntrack.util;

import com.airtribe.learntrack.exception.InvalidInputException;

public class InputValidator {

    // Validate non-empty string
    public static String validateNonEmpty(String input, String fieldName) throws InvalidInputException {
        if (input == null || input.trim().isEmpty()) {
            throw new InvalidInputException(fieldName + " cannot be empty.");
        }
        return input.trim();
    }

    // Validate positive integer
    public static int validatePositiveInt(int value, String fieldName) throws InvalidInputException {
        if (value <= 0) {
            throw new InvalidInputException(fieldName + " must be a positive number.");
        }
        return value;
    }

    // Validate email format (simple check)
    public static String validateEmail(String email) throws InvalidInputException {
        if (email == null || !email.contains("@") || !email.contains(".")) {
            throw new InvalidInputException("Invalid email format.");
        }
        return email.trim();
    }

    // Validate enrollment status input
    public static String validateStatus(String status) throws InvalidInputException {
        if (!(status.equalsIgnoreCase("ACTIVE") ||
                status.equalsIgnoreCase("COMPLETED") ||
                status.equalsIgnoreCase("CANCELLED"))) {
            throw new InvalidInputException("Invalid status. Allowed values: ACTIVE, COMPLETED, CANCELLED.");
        }
        return status.toUpperCase();
    }
}
