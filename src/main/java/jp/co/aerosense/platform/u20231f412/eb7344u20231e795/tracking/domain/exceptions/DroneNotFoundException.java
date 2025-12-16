package jp.co.aerosense.platform.u20231f412.eb7344u20231e795.tracking.domain.exceptions;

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
