package jp.co.aerosense.platform.u20231f412.eb7344u20231e795.assignments.domain.services;

import jp.co.aerosense.platform.u20231f412.eb7344u20231e795.assignments.domain.model.aggregates.Drone;
import jp.co.aerosense.platform.u20231f412.eb7344u20231e795.assignments.domain.model.queries.GetAllDronesQuery;

import java.util.List;

/**
 * Service interface for handling drone-related queries.
 * Defines operations for retrieving drone information.
 * 
 * @author [Your Name]
 */
public interface DroneQueryService {
    /**
     * Handles retrieving all drones.
     *
     * @param query The query
     * @return List of all drones
     */
    List<Drone> handle(GetAllDronesQuery query);
}
