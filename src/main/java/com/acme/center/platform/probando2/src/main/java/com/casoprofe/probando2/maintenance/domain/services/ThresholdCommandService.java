package com.casoprofe.probando2.maintenance.domain.services;

import com.casoprofe.probando2.maintenance.domain.model.commands.SeedThresholdsCommand;

/**
 * Threshold Command Service Interface
 * <p>
 * Service interface for handling threshold commands.
 * </p>
 *
 * @author Carlos Flores
 */
public interface ThresholdCommandService {

    /**
     * Handles the seed thresholds command
     *
     * @param command the seed command
     */
    void handle(SeedThresholdsCommand command);
}

