package com.mehdiben.calculimpots;

/**
 * Exception thrown when the provided income is invalid (i.e. negative)
 */
public class InvalidIncomeException extends IllegalArgumentException {
    public InvalidIncomeException(String message) {
        super(message);
    }
}
