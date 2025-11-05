package com.transaction.transactionengine.exceptions;


public class InvalidServiceException extends RuntimeException{
    public InvalidServiceException(String message) {
        super(message);
    }
}
