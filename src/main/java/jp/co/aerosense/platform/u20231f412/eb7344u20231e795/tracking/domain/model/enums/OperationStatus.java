package jp.co.aerosense.platform.u20231f412.eb7344u20231e795.tracking.domain.model.enums;

/**
 * Enumeration representing the operation status of a flight record.
 * 
 * @author [Your Name]
 */
public enum OperationStatus {
    IDLE(0),
    IN_FLIGHT(1);

    private final int id;

    OperationStatus(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    /**
     * Converts a string to OperationStatus enum.
     *
     * @param value The string value to convert
     * @return The corresponding OperationStatus
     * @throws IllegalArgumentException if the value doesn't match any enum value
     */
    public static OperationStatus fromString(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Operation status cannot be null or empty");
        }
        try {
            return OperationStatus.valueOf(value.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid operation status: " + value);
        }
    }
}
