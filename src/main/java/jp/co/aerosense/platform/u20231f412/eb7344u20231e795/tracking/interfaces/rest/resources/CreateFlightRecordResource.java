package jp.co.aerosense.platform.u20231f412.eb7344u20231e795.tracking.interfaces.rest.resources;

import jakarta.validation.constraints.*;

/**
 * Resource for creating a flight record.
 * 
 * @author [Your Name]
 */
public record CreateFlightRecordResource(
        @NotBlank(message = "Drone serial number is required")
        @Pattern(regexp = "^DRN-[A-Z0-9]{4}-[A-Z0-9]{2}$", message = "Drone serial number must be in format DRN-XXXX-YY")
        String droneSerialNumber,

        @NotBlank(message = "Operation status is required")
        String operationStatus,

        @NotNull(message = "Target altitude is required")
        @DecimalMin(value = "50.0", message = "Target altitude must be at least 50.0 meters")
        @DecimalMax(value = "500.0", message = "Target altitude must be at most 500.0 meters")
        Double targetAltitude,

        @NotNull(message = "Current altitude is required")
        @Positive(message = "Current altitude must be positive")
        Double currentAltitude,

        @NotNull(message = "Battery level is required")
        @DecimalMin(value = "0.0", message = "Battery level must be at least 0.0")
        @DecimalMax(value = "100.0", message = "Battery level must be at most 100.0")
        Double batteryLevel,

        @NotBlank(message = "Flight state is required")
        String flightState,

        @NotBlank(message = "Recorded at timestamp is required")
        @Pattern(regexp = "^\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}$", message = "Recorded at must be in format yyyy-MM-dd HH:mm:ss")
        String recordedAt
) {}
