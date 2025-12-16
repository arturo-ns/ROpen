package com.acme.pc2.assignments.interfaces.rest.transform;

import com.acme.pc2.assignments.domain.model.aggregates.Drone;
import com.acme.pc2.assignments.interfaces.rest.resources.DroneResource;

/**
 * Assembler for transforming Drone entity to DroneResource.
 * 
 * @author [Your Name]
 */
public class DroneResourceFromEntityAssembler {
    public static DroneResource toResourceFromEntity(Drone drone) {
        return new DroneResource(
                drone.getId(),
                drone.getSerialNumberValue(),
                drone.getCustomerId(),
                drone.getPreferredAltitude()
        );
    }
}
