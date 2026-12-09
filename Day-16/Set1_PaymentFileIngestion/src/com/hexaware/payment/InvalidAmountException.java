package com.hexaware.payment;

public class InvalidAmountException extends ValidationException {
    public InvalidAmountException(String message) { super(message); }
    public InvalidAmountException(String message, Throwable cause) { super(message, cause); }
}
