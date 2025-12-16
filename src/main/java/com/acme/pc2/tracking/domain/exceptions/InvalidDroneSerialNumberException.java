package com.acme.pc2.tracking.domain.exceptions;

/**
 * Exception thrown when a drone serial number is invalid.
 * 
 * @author [Your Name]
 */
public class InvalidDroneSerialNumberException extends RuntimeException {
    public InvalidDroneSerialNumberException(String message) {
        super(message);
    }
}
