package jp.co.aerosense.platform.u20231f412.eb7344u20231e795.assignments.infrastructure.configuration;

import jp.co.aerosense.platform.u20231f412.eb7344u20231e795.assignments.domain.model.aggregates.Drone;
import jp.co.aerosense.platform.u20231f412.eb7344u20231e795.assignments.infrastructure.persistence.jpa.repositories.DroneRepository;
import jp.co.aerosense.platform.u20231f412.eb7344u20231e795.shared.domain.model.valueobjects.DroneSerialNumber;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

/**
 * Initializes drone data when the application is ready.
 * Populates the database with initial drone records.
 * 
 * @author [Your Name]
 */
@Component
public class DroneDataInitializer {
    private final DroneRepository droneRepository;

    public DroneDataInitializer(DroneRepository droneRepository) {
        this.droneRepository = droneRepository;
    }

    @EventListener(ApplicationReadyEvent.class)
    public void initializeDrones() {
        if (droneRepository.count() == 0) {
            // Create initial drones
            Drone drone1 = new Drone(new DroneSerialNumber("DRN-AX23-FL"), 3L, 120.0);
            Drone drone2 = new Drone(new DroneSerialNumber("DRN-BQ11-RS"), 5L, 200.0);
            Drone drone3 = new Drone(new DroneSerialNumber("DRN-CM77-ZP"), 2L, 150.0);
            Drone drone4 = new Drone(new DroneSerialNumber("DRN-DX90-TQ"), 1L, 180.0);

            droneRepository.save(drone1);
            droneRepository.save(drone2);
            droneRepository.save(drone3);
            droneRepository.save(drone4);
        }
    }
}
