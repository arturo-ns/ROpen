package com.acme.pc2.assignments.infrastructure.persistence.jpa.repositories;

import com.acme.pc2.assignments.domain.model.aggregates.Drone;
import com.acme.pc2.shared.domain.model.valueobjects.DroneSerialNumber;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository interface for Drone aggregate.
 * Provides data access operations for Drone entities.
 * 
 * @author [Your Name]
 */
@Repository
public interface DroneRepository extends JpaRepository<Drone, Long> {
    /**
     * Finds a drone by its serial number.
     *
     * @param serialNumber The serial number value
     * @return Optional containing the Drone if found
     */
    @Query("SELECT d FROM Drone d WHERE d.serialNumber.value = :serialNumber")
    Optional<Drone> findBySerialNumberValue(@Param("serialNumber") String serialNumber);
}
