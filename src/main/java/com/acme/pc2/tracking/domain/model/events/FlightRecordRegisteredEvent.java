package com.acme.pc2.tracking.domain.model.events;

import com.acme.pc2.shared.domain.model.valueobjects.DroneSerialNumber;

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
