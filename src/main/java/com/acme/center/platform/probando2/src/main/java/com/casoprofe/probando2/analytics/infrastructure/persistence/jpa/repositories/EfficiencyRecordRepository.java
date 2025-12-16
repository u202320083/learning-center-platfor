package com.casoprofe.probando2.analytics.infrastructure.persistence.jpa.repositories;

import com.casoprofe.probando2.analytics.domain.model.aggregates.EfficiencyRecord;
import com.casoprofe.probando2.shared.domain.model.valueobjects.FirstStudentBusVin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;

/**
 * Efficiency Record Repository
 * <p>
 * JPA repository for EfficiencyRecord aggregate.
 * </p>
 *
 * @author Carlos Flores
 */
@Repository
public interface EfficiencyRecordRepository extends JpaRepository<EfficiencyRecord, Long> {

    /**
     * Checks if an efficiency record exists for a given VIN and date range (same day)
     *
     * @param firstStudentBusVin the bus VIN
     * @param startOfDay the start of the day
     * @param endOfDay the end of the day
     * @return true if exists, false otherwise
     */
    boolean existsByFirstStudentBusVinAndCalculatedAtBetween(
            FirstStudentBusVin firstStudentBusVin,
            Date startOfDay,
            Date endOfDay
    );
}

