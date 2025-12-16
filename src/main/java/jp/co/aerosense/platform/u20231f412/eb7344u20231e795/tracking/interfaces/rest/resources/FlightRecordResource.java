package jp.co.aerosense.platform.u20231f412.eb7344u20231e795.tracking.interfaces.rest.resources;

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
