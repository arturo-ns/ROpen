package jp.co.aerosense.platform.u20231f412.eb7344u20231e795.tracking.interfaces.rest;

import jp.co.aerosense.platform.u20231f412.eb7344u20231e795.tracking.domain.model.commands.CreateFlightRecordCommand;
import jp.co.aerosense.platform.u20231f412.eb7344u20231e795.tracking.domain.services.FlightRecordCommandService;
import jp.co.aerosense.platform.u20231f412.eb7344u20231e795.tracking.interfaces.rest.resources.CreateFlightRecordResource;
import jp.co.aerosense.platform.u20231f412.eb7344u20231e795.tracking.interfaces.rest.resources.FlightRecordResource;
import jp.co.aerosense.platform.u20231f412.eb7344u20231e795.tracking.interfaces.rest.transform.CreateFlightRecordCommandFromResourceAssembler;
import jp.co.aerosense.platform.u20231f412.eb7344u20231e795.tracking.interfaces.rest.transform.FlightRecordResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

/**
 * REST Controller for managing flight records.
 * Exposes endpoints for creating flight record resources.
 * 
 * @author [Your Name]
 */
@RestController
@RequestMapping("/api/v1/flight-records")
@Tag(name = "Flight Records", description = "Flight Record Management Endpoints")
public class FlightRecordsController {
    private final FlightRecordCommandService flightRecordCommandService;

    public FlightRecordsController(FlightRecordCommandService flightRecordCommandService) {
        this.flightRecordCommandService = flightRecordCommandService;
    }

    @PostMapping(consumes = APPLICATION_JSON_VALUE)
    @Operation(summary = "Create a new flight record", description = "Create a new flight record")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Flight record created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input or business rule violation"),
            @ApiResponse(responseCode = "404", description = "Drone not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<FlightRecordResource> createFlightRecord(@Valid @RequestBody CreateFlightRecordResource resource) {
        var createFlightRecordCommand = CreateFlightRecordCommandFromResourceAssembler.toCommandFromResource(resource);
        var flightRecord = flightRecordCommandService.handle(createFlightRecordCommand);

        if (flightRecord.isEmpty()) {
            throw new RuntimeException("Error creating flight record");
        }

        var flightRecordResource = FlightRecordResourceFromEntityAssembler.toResourceFromEntity(flightRecord.get());
        return new ResponseEntity<>(flightRecordResource, HttpStatus.CREATED);
    }
}
