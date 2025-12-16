package com.acme.pc2.assignments.application.internal.eventhandlers;

import com.acme.pc2.assignments.domain.model.aggregates.Drone;
import com.acme.pc2.assignments.infrastructure.persistence.jpa.repositories.DroneRepository;
import com.acme.pc2.tracking.domain.model.events.FlightRecordRegisteredEvent;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * Event handler for FlightRecordRegisteredEvent.
 * Updates the preferred altitude of the drone if the target altitude is different.
 * 
 * @author [Your Name]
 */
@Component
public class FlightRecordRegisteredEventHandler {
    private final DroneRepository droneRepository;

    public FlightRecordRegisteredEventHandler(DroneRepository droneRepository) {
        this.droneRepository = droneRepository;
    }

    @EventListener
    @Async
    @Transactional
    public void handle(FlightRecordRegisteredEvent event) {
        Optional<Drone> droneOpt = droneRepository.findBySerialNumberValue(event.droneSerialNumber().getValue());
        
        if (droneOpt.isPresent()) {
            Drone drone = droneOpt.get();
            // Update preferred altitude if target altitude is different
            if (!drone.getPreferredAltitude().equals(event.targetAltitude())) {
                drone.updatePreferredAltitude(event.targetAltitude());
                droneRepository.save(drone);
            }
        }
    }
}
