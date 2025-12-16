package jp.co.aerosense.platform.u20231f412.eb7344u20231e795.assignments.interfaces.rest.transform;

import jp.co.aerosense.platform.u20231f412.eb7344u20231e795.assignments.domain.model.aggregates.Drone;
import jp.co.aerosense.platform.u20231f412.eb7344u20231e795.assignments.interfaces.rest.resources.DroneResource;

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
