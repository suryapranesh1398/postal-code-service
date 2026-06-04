package com.rapid.oms.postalcode.exception;

/**
 * Exception thrown when a postal code is not found
 */
public class PostalCodeNotFoundException extends RuntimeException {
    
    public PostalCodeNotFoundException(String message) {
        super(message);
    }
    
    public PostalCodeNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
