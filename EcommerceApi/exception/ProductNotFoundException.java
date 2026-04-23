package com.ws101.Cardeno.Gabito.EcommerceApi.exception;

/**
 * Custom exception thrown when a requested product is not found
 */
public class ProductNotFoundException extends RuntimeException {
    
    public ProductNotFoundException(Long id) {
        super("Product with ID " + id + " not found");
    }
    
    public ProductNotFoundException(String message) {
        super(message);
    }
}
