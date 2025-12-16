package com.examen1.monitoring.domain.services;


import com.examen1.monitoring.domain.model.aggregates.MaintenanceTask;
import com.examen1.monitoring.domain.model.commands.CreateMaintenanceTaskCommand;

import java.util.Optional;

/**
 * Maintenance Task Command Service
 * <p>
 * Interface for handling maintenance task commands.
 * </p>
 *
 * @author [Your Name]
 */
public interface MaintenanceTaskCommandService {
    /**
     * Handles the create maintenance task command
     *
     * @param command the create command
     * @return an Optional containing the created maintenance task
     */
    Optional<MaintenanceTask> handle(CreateMaintenanceTaskCommand command);
}

