package com.acme.pc2.tracking.interfaces.rest.transform;

import com.acme.pc2.tracking.domain.model.aggregates.FlightRecord;
import com.acme.pc2.tracking.interfaces.rest.resources.FlightRecordResource;

import java.time.format.DateTimeFormatter;

/**
 * Assembler for transforming FlightRecord entity to FlightRecordResource.
 * 
 * @author [Your Name]
 */
public class FlightRecordResourceFromEntityAssembler {
    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static FlightRecordResource toResourceFromEntity(FlightRecord flightRecord) {
        return new FlightRecordResource(
                flightRecord.getId(),
                flightRecord.getDroneSerialNumberValue(),
                flightRecord.getOperationStatus().name(),
                flightRecord.getTargetAltitude(),
                flightRecord.getCurrentAltitude(),
                flightRecord.getBatteryLevel(),
                flightRecord.getFlightState().name(),
                flightRecord.getRecordedAt().format(DATE_TIME_FORMATTER)
        );
    }
}
