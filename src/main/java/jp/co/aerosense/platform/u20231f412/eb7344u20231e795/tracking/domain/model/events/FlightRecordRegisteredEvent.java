package jp.co.aerosense.platform.u20231f412.eb7344u20231e795.tracking.domain.model.events;

import jp.co.aerosense.platform.u20231f412.eb7344u20231e795.shared.domain.model.valueobjects.DroneSerialNumber;

/**
 * Integration event that is emitted when a flight record is registered.
 * Contains the drone serial number and target altitude from the registered flight record.
 * 
 * @author [Your Name]
 */
public record FlightRecordRegisteredEvent(
        DroneSerialNumber droneSerialNumber,
        Double targetAltitude
) {}
