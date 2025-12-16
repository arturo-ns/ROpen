package jp.co.aerosense.platform.u20231f412.eb7344u20231e795.tracking.domain.model.aggregates;

import jp.co.aerosense.platform.u20231f412.eb7344u20231e795.shared.domain.model.aggregates.AuditableAbstractAggregateRoot;
import jp.co.aerosense.platform.u20231f412.eb7344u20231e795.shared.domain.model.valueobjects.DroneSerialNumber;
import jp.co.aerosense.platform.u20231f412.eb7344u20231e795.tracking.domain.model.enums.FlightState;
import jp.co.aerosense.platform.u20231f412.eb7344u20231e795.tracking.domain.model.enums.OperationStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;

import java.time.LocalDateTime;

/**
 * Represents a Flight Record in the AeroSense system.
 * This aggregate root manages the lifecycle of a Flight Record, including
 * flight status, altitudes, battery level, and flight state.
 * 
 * @author [Your Name]
 */
@Entity
public class FlightRecord extends AuditableAbstractAggregateRoot<FlightRecord> {

    @Getter
    @Embedded
    @Column(name = "drone_serial_number")
    private DroneSerialNumber droneSerialNumber;

    @Getter
    @Enumerated(EnumType.STRING)
    @Column(name = "operation_status", nullable = false)
    private OperationStatus operationStatus;

    @Getter
    @Column(name = "target_altitude", nullable = false)
    private Double targetAltitude;

    @Getter
    @Column(name = "current_altitude", nullable = false)
    private Double currentAltitude;

    @Getter
    @Column(name = "battery_level", nullable = false)
    private Double batteryLevel;

    @Getter
    @Enumerated(EnumType.STRING)
    @Column(name = "flight_state", nullable = false)
    private FlightState flightState;

    @Getter
    @Column(name = "recorded_at", nullable = false)
    private LocalDateTime recordedAt;

    public FlightRecord() {
        super();
    }

    /**
     * Constructs a new FlightRecord with the provided details.
     *
     * @param droneSerialNumber The drone serial number (must match existing drone)
     * @param operationStatus The operation status
     * @param targetAltitude The target altitude in meters (must be between 50.0 and 500.0)
     * @param currentAltitude The current altitude in meters (must be positive)
     * @param batteryLevel The battery level (must be between 0.0 and 100.0)
     * @param flightState The flight state
     * @param recordedAt The recorded timestamp (must not be in the future)
     */
    public FlightRecord(DroneSerialNumber droneSerialNumber, OperationStatus operationStatus,
            Double targetAltitude, Double currentAltitude, Double batteryLevel,
            FlightState flightState, LocalDateTime recordedAt) {
        this();
        
        if (droneSerialNumber == null) {
            throw new IllegalArgumentException("Drone serial number is required");
        }
        if (operationStatus == null) {
            throw new IllegalArgumentException("Operation status is required");
        }
        if (targetAltitude == null || targetAltitude < 50.0 || targetAltitude > 500.0) {
            throw new IllegalArgumentException("Target altitude must be between 50.0 and 500.0 meters");
        }
        if (currentAltitude == null || currentAltitude <= 0) {
            throw new IllegalArgumentException("Current altitude must be positive");
        }
        if (batteryLevel == null || batteryLevel < 0.0 || batteryLevel > 100.0) {
            throw new IllegalArgumentException("Battery level must be between 0.0 and 100.0");
        }
        if (flightState == null) {
            throw new IllegalArgumentException("Flight state is required");
        }
        if (recordedAt == null) {
            throw new IllegalArgumentException("Recorded at timestamp is required");
        }
        if (recordedAt.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("Recorded at timestamp cannot be in the future");
        }
        
        this.droneSerialNumber = droneSerialNumber;
        this.operationStatus = operationStatus;
        this.targetAltitude = targetAltitude;
        this.currentAltitude = currentAltitude;
        this.batteryLevel = batteryLevel;
        this.flightState = flightState;
        this.recordedAt = recordedAt;
    }

    public String getDroneSerialNumberValue() {
        return this.droneSerialNumber != null ? this.droneSerialNumber.getValue() : null;
    }
}
