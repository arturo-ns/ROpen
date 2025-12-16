package jp.co.aerosense.platform.u20231f412.eb7344u20231e795.tracking.domain.services;

import jp.co.aerosense.platform.u20231f412.eb7344u20231e795.tracking.domain.model.aggregates.FlightRecord;
import jp.co.aerosense.platform.u20231f412.eb7344u20231e795.tracking.domain.model.commands.CreateFlightRecordCommand;

import java.util.Optional;

/**
 * Service interface for handling flight record-related commands.
 * Defines operations for creating and managing flight records.
 * 
 * @author [Your Name]
 */
public interface FlightRecordCommandService {
    /**
     * Handles the creation of a new flight record.
     *
     * @param command The command containing flight record details
     * @return Optional containing the created FlightRecord if successful
     */
    Optional<FlightRecord> handle(CreateFlightRecordCommand command);
}
