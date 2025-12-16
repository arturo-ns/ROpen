package jp.co.aerosense.platform.u20231f412.eb7344u20231e795.tracking.interfaces.rest.transform;

import jp.co.aerosense.platform.u20231f412.eb7344u20231e795.tracking.domain.model.commands.CreateFlightRecordCommand;
import jp.co.aerosense.platform.u20231f412.eb7344u20231e795.tracking.interfaces.rest.resources.CreateFlightRecordResource;

/**
 * Assembler for transforming CreateFlightRecordResource to CreateFlightRecordCommand.
 * 
 * @author [Your Name]
 */
public class CreateFlightRecordCommandFromResourceAssembler {
    public static CreateFlightRecordCommand toCommandFromResource(CreateFlightRecordResource resource) {
        return new CreateFlightRecordCommand(
                resource.droneSerialNumber(),
                resource.operationStatus(),
                resource.targetAltitude(),
                resource.currentAltitude(),
                resource.batteryLevel(),
                resource.flightState(),
                resource.recordedAt()
        );
    }
}
