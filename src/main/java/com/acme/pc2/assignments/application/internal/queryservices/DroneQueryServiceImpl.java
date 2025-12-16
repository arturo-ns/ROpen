package com.acme.pc2.assignments.application.internal.queryservices;

import com.acme.pc2.assignments.domain.model.aggregates.Drone;
import com.acme.pc2.assignments.domain.model.queries.GetAllDronesQuery;
import com.acme.pc2.assignments.domain.services.DroneQueryService;
import com.acme.pc2.assignments.infrastructure.persistence.jpa.repositories.DroneRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implementation of the {@link DroneQueryService} interface.
 * Handles the business logic for retrieving drone information.
 * 
 * @author [Your Name]
 */
@Service
public class DroneQueryServiceImpl implements DroneQueryService {
    private final DroneRepository droneRepository;

    public DroneQueryServiceImpl(DroneRepository droneRepository) {
        this.droneRepository = droneRepository;
    }

    @Override
    public List<Drone> handle(GetAllDronesQuery query) {
        return droneRepository.findAll();
    }
}
