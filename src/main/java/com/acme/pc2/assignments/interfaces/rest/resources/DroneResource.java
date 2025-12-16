package com.acme.pc2.assignments.interfaces.rest.resources;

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
