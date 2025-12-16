package jp.co.aerosense.platform.u20231f412.eb7344u20231e795.assignments.interfaces.rest.resources;

/**
 * Resource representing a drone.
 * 
 * @author [Your Name]
 */
public record DroneResource(
        Long id,
        String serialNumber,
        Long customerId,
        Double preferredAltitude
) {}
