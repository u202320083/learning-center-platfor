package com.examen1.inspections.infrastructure.persistence.jpa.repositories;

import com.examen1.inspections.domain.model.aggregate.InspectionRecord;
import com.examen1.shared.domain.model.valueobjects.VehicleCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

/**
 * Inspection Record Repository
 * <p>
 * JPA repository for the InspectionRecord aggregate root.
 * </p>
 *
 * @author [Your Name]
 */
@Repository
public interface InspectionRecordRepository extends JpaRepository<InspectionRecord, Long> {
    /**
     * Checks if an inspection record exists for the given vehicle code within the specified date range
     *
     * @param vehicleCode the vehicle code
     * @param start the start of the date range (inclusive)
     * @param end the end of the date range (inclusive)
     * @return true if exists, false otherwise
     */
    boolean existsByVehicleCodeAndInspectedAtBetween(VehicleCode vehicleCode, LocalDateTime start, LocalDateTime end);
}

