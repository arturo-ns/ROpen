package jp.co.aerosense.platform.u20231f412.eb7344u20231e795.tracking.domain.model.enums;

/**
 * Enumeration representing the flight state of a flight record.
 * 
 * @author [Your Name]
 */
public enum FlightState {
    ASCENDING(0),
    CRUISING(1),
    DESCENDING(2);

    private final int id;

    FlightState(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    /**
     * Converts a string to FlightState enum.
     *
     * @param value The string value to convert
     * @return The corresponding FlightState
     * @throws IllegalArgumentException if the value doesn't match any enum value
     */
    public static FlightState fromString(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Flight state cannot be null or empty");
        }
        try {
            return FlightState.valueOf(value.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid flight state: " + value);
        }
    }
}
