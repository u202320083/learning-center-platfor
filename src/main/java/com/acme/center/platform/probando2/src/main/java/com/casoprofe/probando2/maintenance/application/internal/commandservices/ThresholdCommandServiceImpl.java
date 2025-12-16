package com.casoprofe.probando2.maintenance.application.internal.commandservices;

import com.casoprofe.probando2.maintenance.domain.model.aggregates.Threshold;
import com.casoprofe.probando2.maintenance.domain.model.commands.SeedThresholdsCommand;
import com.casoprofe.probando2.maintenance.domain.services.ThresholdCommandService;
import com.casoprofe.probando2.maintenance.infrastructure.persistence.jpa.repositories.ThresholdRepository;
import org.springframework.stereotype.Service;

/**
 * Threshold Command Service Implementation
 * <p>
 * Implementation of {@link ThresholdCommandService} to handle threshold commands.
 * This service populates the thresholds table with the initial data as specified in the requirements.
 * </p>
 *
 * @author Carlos Flores
 */
@Service
public class ThresholdCommandServiceImpl implements ThresholdCommandService {

    private final ThresholdRepository thresholdRepository;

    /**
     * Constructor
     *
     * @param thresholdRepository the threshold repository
     */
    public ThresholdCommandServiceImpl(ThresholdRepository thresholdRepository) {
        this.thresholdRepository = thresholdRepository;
    }

    /**
     * Handles the seed thresholds command
     * <p>
     * This method populates the thresholds table with the exact data specified in the requirements:
     * <ul>
     *   <li>id: 1, A: 10 to 15</li>
     *   <li>id: 2, B: 8 to 12</li>
     *   <li>id: 3, C: 6 to 10</li>
     *   <li>id: 4, D: 5 to 8</li>
     * </ul>
     * </p>
     *
     * @param command the seed command
     */
    @Override
    public void handle(SeedThresholdsCommand command) {
        // id: 1, A: 10 to 15
        seedThresholdIfNotExists("A", 10.0, 15.0);

        // id: 2, B: 8 to 12
        seedThresholdIfNotExists("B", 8.0, 12.0);

        // id: 3, C: 6 to 10
        seedThresholdIfNotExists("C", 6.0, 10.0);

        // id: 4, D: 5 to 8
        seedThresholdIfNotExists("D", 5.0, 8.0);
    }

    /**
     * Seeds a threshold if it doesn't already exist
     *
     * @param fuelTankType the fuel tank type
     * @param minAverage the minimum average
     * @param maxAverage the maximum average
     */
    private void seedThresholdIfNotExists(String fuelTankType, Double minAverage, Double maxAverage) {
        if (!thresholdRepository.existsByFuelTankType(fuelTankType)) {
            var threshold = new Threshold(fuelTankType, minAverage, maxAverage);
            thresholdRepository.save(threshold);
        }
    }
}

