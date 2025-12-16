package jp.co.aerosense.platform.u20231f412.eb7344u20231e795.assignments.application.internal.queryservices;

import jp.co.aerosense.platform.u20231f412.eb7344u20231e795.assignments.domain.model.aggregates.Drone;
import jp.co.aerosense.platform.u20231f412.eb7344u20231e795.assignments.domain.model.queries.GetAllDronesQuery;
import jp.co.aerosense.platform.u20231f412.eb7344u20231e795.assignments.domain.services.DroneQueryService;
import jp.co.aerosense.platform.u20231f412.eb7344u20231e795.assignments.infrastructure.persistence.jpa.repositories.DroneRepository;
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
