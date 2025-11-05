package com.transaction.transactionengine.exceptions;

public class InvalidSubscriberException extends RuntimeException{
    public InvalidSubscriberException(String message) {
        super(message);
    }
}
