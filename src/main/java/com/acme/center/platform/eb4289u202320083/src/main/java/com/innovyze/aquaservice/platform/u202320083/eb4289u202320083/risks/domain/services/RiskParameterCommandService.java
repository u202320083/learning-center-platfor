package com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.risks.domain.services;

import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.risks.domain.model.commands.SeedRiskParameterCommand;

/**
 * RiskParameterCommandService
 * Service that handles risk parameter commands
 */
public interface RiskParameterCommandService {
    /**
     * Handle a seed risk parameter command
     * @param command The seed risk parameter command
     * @see SeedRiskParameterCommand
     */
    void handle(SeedRiskParameterCommand command);
}
