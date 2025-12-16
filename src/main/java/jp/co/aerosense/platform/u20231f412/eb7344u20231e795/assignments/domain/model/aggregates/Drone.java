package jp.co.aerosense.platform.u20231f412.eb7344u20231e795.assignments.domain.model.aggregates;

import jp.co.aerosense.platform.u20231f412.eb7344u20231e795.shared.domain.model.aggregates.AuditableAbstractAggregateRoot;
import jp.co.aerosense.platform.u20231f412.eb7344u20231e795.shared.domain.model.valueobjects.DroneSerialNumber;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import lombok.Getter;

/**
 * Represents a Drone in the AeroSense system.
 * This aggregate root manages the lifecycle of a Drone, including its
 * serial number, customer ID, and preferred altitude.
 * 
 * @author [Your Name]
 */
@Entity
public class Drone extends AuditableAbstractAggregateRoot<Drone> {

    @Getter
    @Embedded
    @Column(name = "serial_number")
    private DroneSerialNumber serialNumber;

    @Getter
    @Column(name = "customer_id", nullable = false)
    private Long customerId;

    @Getter
    @Column(name = "preferred_altitude", nullable = false)
    private Double preferredAltitude;

    public Drone() {
        super();
    }

    /**
     * Constructs a new Drone with the provided details.
     *
     * @param serialNumber The serial number of the drone
     * @param customerId The customer ID (must be positive)
     * @param preferredAltitude The preferred altitude in meters (must be positive)
     */
    public Drone(DroneSerialNumber serialNumber, Long customerId, Double preferredAltitude) {
        this();
        if (customerId == null || customerId <= 0) {
            throw new IllegalArgumentException("Customer ID must be positive");
        }
        if (preferredAltitude == null || preferredAltitude <= 0) {
            throw new IllegalArgumentException("Preferred altitude must be positive");
        }
        this.serialNumber = serialNumber;
        this.customerId = customerId;
        this.preferredAltitude = preferredAltitude;
    }

    /**
     * Updates the preferred altitude of the drone.
     *
     * @param newPreferredAltitude The new preferred altitude (must be positive)
     */
    public void updatePreferredAltitude(Double newPreferredAltitude) {
        if (newPreferredAltitude == null || newPreferredAltitude <= 0) {
            throw new IllegalArgumentException("Preferred altitude must be positive");
        }
        this.preferredAltitude = newPreferredAltitude;
    }

    public String getSerialNumberValue() {
        return this.serialNumber != null ? this.serialNumber.getValue() : null;
    }
}
