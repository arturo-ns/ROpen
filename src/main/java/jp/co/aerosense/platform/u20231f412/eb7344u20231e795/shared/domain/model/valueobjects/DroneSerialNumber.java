package jp.co.aerosense.platform.u20231f412.eb7344u20231e795.shared.domain.model.valueobjects;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;

import java.util.regex.Pattern;

/**
 * Value object representing a drone serial number.
 * Ensures the serial number follows the format "DRN-XXXX-YY" where XXXX are alphanumeric characters
 * and YY are alphanumeric characters.
 * 
 * @author [Your Name]
 */
@Embeddable
@Getter
public class DroneSerialNumber {
    private static final String SERIAL_NUMBER_PATTERN = "^DRN-[A-Z0-9]{4}-[A-Z0-9]{2}$";
    private static final Pattern pattern = Pattern.compile(SERIAL_NUMBER_PATTERN);

    @Column(name = "serial_number", nullable = false)
    private String value;

    public DroneSerialNumber() {
    }

    /**
     * Constructs a DroneSerialNumber with the provided value.
     *
     * @param value The serial number string
     * @throws IllegalArgumentException if the value is null, empty, or doesn't match the required format
     */
    public DroneSerialNumber(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Drone serial number cannot be null or empty");
        }
        String trimmedValue = value.trim().toUpperCase();
        if (!pattern.matcher(trimmedValue).matches()) {
            throw new IllegalArgumentException("Invalid drone serial number format. Must be DRN-XXXX-YY: " + value);
        }
        this.value = trimmedValue;
    }
}
