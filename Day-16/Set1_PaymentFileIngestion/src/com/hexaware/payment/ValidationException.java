package com.hexaware.payment;

public class ValidationException extends PaymentException {
    public ValidationException(String message) { super(message); }
    public ValidationException(String message, Throwable cause) { super(message, cause); }
}
