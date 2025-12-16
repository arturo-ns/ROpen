package com.acme.pc2.tracking.domain.exceptions;

/**
 * Exception thrown when an operation status is invalid.
 * 
 * @author [Your Name]
 */
public class InvalidOperationStatusException extends RuntimeException {
    public InvalidOperationStatusException(String message) {
        super(message);
    }
}
