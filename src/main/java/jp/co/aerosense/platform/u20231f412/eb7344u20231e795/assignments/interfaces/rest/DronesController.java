package jp.co.aerosense.platform.u20231f412.eb7344u20231e795.assignments.interfaces.rest;

import jp.co.aerosense.platform.u20231f412.eb7344u20231e795.assignments.domain.model.queries.GetAllDronesQuery;
import jp.co.aerosense.platform.u20231f412.eb7344u20231e795.assignments.domain.services.DroneQueryService;
import jp.co.aerosense.platform.u20231f412.eb7344u20231e795.assignments.interfaces.rest.resources.DroneResource;
import jp.co.aerosense.platform.u20231f412.eb7344u20231e795.assignments.interfaces.rest.transform.DroneResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

/**
 * REST Controller for managing drones.
 * Exposes endpoints for retrieving drone resources.
 * 
 * @author [Your Name]
 */
@RestController
@RequestMapping("/api/v1/drones")
@Tag(name = "Drones", description = "Drone Management Endpoints")
public class DronesController {
    private final DroneQueryService droneQueryService;

    public DronesController(DroneQueryService droneQueryService) {
        this.droneQueryService = droneQueryService;
    }

    @GetMapping(produces = APPLICATION_JSON_VALUE)
    @Operation(summary = "Get all drones", description = "Retrieve all drones")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Drones retrieved successfully"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<List<DroneResource>> getAllDrones() {
        var drones = droneQueryService.handle(new GetAllDronesQuery());
        var droneResources = drones.stream()
                .map(DroneResourceFromEntityAssembler::toResourceFromEntity)
                .toList();
        return new ResponseEntity<>(droneResources, HttpStatus.OK);
    }
}
