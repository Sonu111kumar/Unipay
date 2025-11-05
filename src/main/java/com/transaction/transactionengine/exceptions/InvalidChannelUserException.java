package com.transaction.transactionengine.exceptions;

public class InvalidChannelUserException extends RuntimeException{
    public InvalidChannelUserException(String message){
        super(message);
    }
}
