package com.acme.pc2.tracking.domain.exceptions;

/**
 * Exception thrown when validation fails.
 * 
 * @author [Your Name]
 */
public class ValidationException extends RuntimeException {
    public ValidationException(String message) {
        super(message);
    }
}
