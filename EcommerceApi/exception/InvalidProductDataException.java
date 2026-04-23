package com.ws101.Cardeno.Gabito.EcommerceApi.exception;

/**
 * Custom exception thrown when invalid request data is provided
 */
public class InvalidProductDataException extends RuntimeException {
    
    public InvalidProductDataException(String message) {
        super(message);
    }
    
    public InvalidProductDataException(String message, Throwable cause) {
        super(message, cause);
    }
}
