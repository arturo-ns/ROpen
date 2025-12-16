package com.acme.pc2.tracking.infrastructure.persistence.jpa.repositories;

import com.acme.pc2.tracking.domain.model.aggregates.FlightRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for FlightRecord aggregate.
 * Provides data access operations for FlightRecord entities.
 * 
 * @author [Your Name]
 */
@Repository
public interface FlightRecordRepository extends JpaRepository<FlightRecord, Long> {
}
