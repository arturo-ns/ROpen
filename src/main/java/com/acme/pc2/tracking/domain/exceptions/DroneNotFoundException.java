package com.acme.pc2.tracking.domain.exceptions;

/**
 * Exception thrown when a drone is not found.
 * 
 * @author [Your Name]
 */
public class DroneNotFoundException extends RuntimeException {
    public DroneNotFoundException(String message) {
        super(message);
    }
}
