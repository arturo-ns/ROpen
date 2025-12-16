package com.acme.pc2.tracking.interfaces.rest.transform;

import com.acme.pc2.tracking.domain.model.commands.CreateFlightRecordCommand;
import com.acme.pc2.tracking.interfaces.rest.resources.CreateFlightRecordResource;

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
