package org.bughunters.com.exceptions;

public class OrderProcessingException extends RuntimeException{
    public OrderProcessingException(String message, Throwable cause) {
        super(message, cause);
    }
}
