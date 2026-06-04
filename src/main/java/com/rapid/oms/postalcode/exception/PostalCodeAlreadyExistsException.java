package com.rapid.oms.postalcode.exception;

/**
 * Exception thrown when a postal code already exists
 */
public class PostalCodeAlreadyExistsException extends RuntimeException {
    
    public PostalCodeAlreadyExistsException(String message) {
        super(message);
    }
    
    public PostalCodeAlreadyExistsException(String message, Throwable cause) {
        super(message, cause);
    }
}
