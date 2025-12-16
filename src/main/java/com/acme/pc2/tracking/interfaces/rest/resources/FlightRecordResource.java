package com.acme.pc2.tracking.interfaces.rest.resources;

/**
 * Resource representing a flight record.
 * 
 * @author [Your Name]
 */
public record FlightRecordResource(
        Long id,
        String droneSerialNumber,
        String operationStatus,
        Double targetAltitude,
        Double currentAltitude,
        Double batteryLevel,
        String flightState,
        String recordedAt
) {}
