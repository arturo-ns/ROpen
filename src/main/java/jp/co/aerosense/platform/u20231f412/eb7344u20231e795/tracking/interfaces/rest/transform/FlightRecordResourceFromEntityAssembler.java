package jp.co.aerosense.platform.u20231f412.eb7344u20231e795.tracking.interfaces.rest.transform;

import jp.co.aerosense.platform.u20231f412.eb7344u20231e795.tracking.domain.model.aggregates.FlightRecord;
import jp.co.aerosense.platform.u20231f412.eb7344u20231e795.tracking.interfaces.rest.resources.FlightRecordResource;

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
