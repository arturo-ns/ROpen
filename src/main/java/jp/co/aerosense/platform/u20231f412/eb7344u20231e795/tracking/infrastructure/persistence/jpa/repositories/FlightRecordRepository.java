package jp.co.aerosense.platform.u20231f412.eb7344u20231e795.tracking.infrastructure.persistence.jpa.repositories;

import jp.co.aerosense.platform.u20231f412.eb7344u20231e795.tracking.domain.model.aggregates.FlightRecord;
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
