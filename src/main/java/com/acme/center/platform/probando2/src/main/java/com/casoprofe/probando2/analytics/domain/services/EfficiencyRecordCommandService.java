package com.casoprofe.probando2.analytics.domain.services;

import com.casoprofe.probando2.analytics.domain.model.aggregates.EfficiencyRecord;
import com.casoprofe.probando2.analytics.domain.model.commands.CreateEfficiencyRecordCommand;

import java.util.Optional;

/**
 * Efficiency Record Command Service Interface
 * <p>
 * Service interface for handling efficiency record commands.
 * </p>
 *
 * @author Carlos Flores
 */
public interface EfficiencyRecordCommandService {

    /**
     * Handles the create efficiency record command
     *
     * @param command the create command
     * @return an Optional containing the created efficiency record
     */
    Optional<EfficiencyRecord> handle(CreateEfficiencyRecordCommand command);
}

