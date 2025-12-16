package com.acme.pc2.tracking.application.internal.commandservices;

import com.acme.pc2.assignments.domain.services.DroneQueryService;
import com.acme.pc2.shared.domain.model.valueobjects.DroneSerialNumber;
import com.acme.pc2.tracking.domain.exceptions.*;
import com.acme.pc2.tracking.domain.model.aggregates.FlightRecord;
import com.acme.pc2.tracking.domain.model.commands.CreateFlightRecordCommand;
import com.acme.pc2.tracking.domain.model.enums.FlightState;
import com.acme.pc2.tracking.domain.model.enums.OperationStatus;
import com.acme.pc2.tracking.domain.services.FlightRecordCommandService;
import com.acme.pc2.tracking.infrastructure.persistence.jpa.repositories.FlightRecordRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Optional;

/**
 * Implementation of the {@link FlightRecordCommandService} interface.
 * Handles the business logic for creating and managing flight records, including
 * validation and event emission.
 * 
 * @author [Your Name]
 */
@Service
public class FlightRecordCommandServiceImpl implements FlightRecordCommandService {
    private final FlightRecordRepository flightRecordRepository;
    private final DroneQueryService droneQueryService;
    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public FlightRecordCommandServiceImpl(
            FlightRecordRepository flightRecordRepository,
            DroneQueryService droneQueryService) {
        this.flightRecordRepository = flightRecordRepository;
        this.droneQueryService = droneQueryService;
    }

    @Override
    @Transactional
    public Optional<FlightRecord> handle(CreateFlightRecordCommand command) {
        // Validate drone serial number format
        DroneSerialNumber droneSerialNumber;
        try {
            droneSerialNumber = new DroneSerialNumber(command.droneSerialNumber());
        } catch (IllegalArgumentException e) {
            throw new InvalidDroneSerialNumberException("value.invalid.drone.serial.number");
        }

        // Validate that drone exists (ACL usage)
        var drones = droneQueryService.handle(new com.acme.pc2.assignments.domain.model.queries.GetAllDronesQuery());
        boolean droneExists = drones.stream()
                .anyMatch(d -> d.getSerialNumberValue().equals(droneSerialNumber.getValue()));
        
        if (!droneExists) {
            throw new DroneNotFoundException("drone.not.found");
        }

        // Validate and parse operation status
        OperationStatus operationStatus;
        try {
            operationStatus = OperationStatus.fromString(command.operationStatus());
        } catch (IllegalArgumentException e) {
            throw new InvalidOperationStatusException("value.invalid.operation.status");
        }

        // Validate target altitude
        if (command.targetAltitude() == null || command.targetAltitude() < 50.0 || command.targetAltitude() > 500.0) {
            throw new ValidationException("target.altitude.invalid.range");
        }

        // Validate current altitude
        if (command.currentAltitude() == null || command.currentAltitude() <= 0) {
            throw new ValidationException("current.altitude.must.be.positive");
        }

        // Validate battery level
        if (command.batteryLevel() == null || command.batteryLevel() < 0.0 || command.batteryLevel() > 100.0) {
            throw new ValidationException("battery.level.invalid.range");
        }

        // Validate and parse flight state
        FlightState flightState;
        try {
            flightState = FlightState.fromString(command.flightState());
        } catch (IllegalArgumentException e) {
            throw new InvalidFlightStateException("value.invalid.flight.state");
        }

        // Validate and parse recordedAt
        LocalDateTime recordedAt;
        try {
            recordedAt = LocalDateTime.parse(command.recordedAt(), DATE_TIME_FORMATTER);
        } catch (DateTimeParseException e) {
            throw new ValidationException("recorded.at.invalid.format");
        }

        if (recordedAt.isAfter(LocalDateTime.now())) {
            throw new ValidationException("recorded.at.cannot.be.future");
        }

        try {
            FlightRecord flightRecord = new FlightRecord(
                    droneSerialNumber,
                    operationStatus,
                    command.targetAltitude(),
                    command.currentAltitude(),
                    command.batteryLevel(),
                    flightState,
                    recordedAt
            );

            // Register domain event
            flightRecord.addDomainEvent(
                    new com.acme.pc2.tracking.domain.model.events.FlightRecordRegisteredEvent(
                            droneSerialNumber,
                            command.targetAltitude()
                    )
            );

            FlightRecord savedFlightRecord = flightRecordRepository.save(flightRecord);
            return Optional.of(savedFlightRecord);
        } catch (Exception e) {
            throw new ValidationException("error.saving.flight.record");
        }
    }
}
