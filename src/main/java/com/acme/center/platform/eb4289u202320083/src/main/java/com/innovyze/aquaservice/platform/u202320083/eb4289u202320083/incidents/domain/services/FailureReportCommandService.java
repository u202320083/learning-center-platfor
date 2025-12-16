package com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.domain.services;

import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.domain.model.aggregates.FailureReport;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.domain.model.commands.CreateFailureReportCommand;

import java.util.Optional;

/**
 * FailureReportCommandService
 * Service that handles failure report commands
 */
public interface FailureReportCommandService {
    /**
     * Handle a create failure report command
     * @param command The create failure report command containing the failure report data
     * @return The created failure report
     * @see CreateFailureReportCommand
     */
    Optional<FailureReport> handle(CreateFailureReportCommand command);
}

