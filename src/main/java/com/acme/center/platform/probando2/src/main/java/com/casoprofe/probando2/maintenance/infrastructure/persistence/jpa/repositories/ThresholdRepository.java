package com.casoprofe.probando2.maintenance.infrastructure.persistence.jpa.repositories;

import com.casoprofe.probando2.maintenance.domain.model.aggregates.Threshold;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Threshold Repository
 * <p>
 * JPA repository for Threshold aggregate.
 * </p>
 *
 * @author Carlos Flores
 */
@Repository
public interface ThresholdRepository extends JpaRepository<Threshold, Long> {

    /**
     * Checks if a threshold exists by fuel tank type
     *
     * @param fuelTankType the fuel tank type
     * @return true if exists, false otherwise
     */
    boolean existsByFuelTankType(String fuelTankType);

    /**
     * Finds a threshold by fuel tank type
     *
     * @param fuelTankType the fuel tank type
     * @return an Optional containing the threshold if found
     */
    Optional<Threshold> findByFuelTankType(String fuelTankType);
}

