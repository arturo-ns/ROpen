package jp.co.aerosense.platform.u20231f412.eb7344u20231e795.tracking.domain.model.commands;

/**
 * Command for creating a new flight record.
 * 
 * @author [Your Name]
 */
public record CreateFlightRecordCommand(
        String droneSerialNumber,
        String operationStatus,
        Double targetAltitude,
        Double currentAltitude,
        Double batteryLevel,
        String flightState,
        String recordedAt
) {}
