package com.examen1.monitoring.application.internal.commandservices;

import com.examen1.monitoring.domain.model.aggregates.MaintenanceTask;
import com.examen1.monitoring.domain.model.commands.CreateMaintenanceTaskCommand;
import com.examen1.monitoring.domain.services.MaintenanceTaskCommandService;
import com.examen1.monitoring.infrastructure.persistence.jpa.repositories.MaintenanceTaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * Implementation of the MaintenanceTaskCommandService interface
 * <p>
 * This class is responsible for handling commands related to the MaintenanceTask aggregate.
 * </p>
 *
 * @author [Your Name]
 */
@Service
public class MaintenanceTaskCommandServiceImpl implements MaintenanceTaskCommandService {
    private final MaintenanceTaskRepository maintenanceTaskRepository;

    /**
     * Constructor
     *
     * @param maintenanceTaskRepository the repository to be used by the class
     */
    public MaintenanceTaskCommandServiceImpl(MaintenanceTaskRepository maintenanceTaskRepository) {
        this.maintenanceTaskRepository = maintenanceTaskRepository;
    }

    /**
     * Handles the create maintenance task command
     *
     * @param command the create command
     * @return an Optional containing the created maintenance task
     */
    @Override
    @Transactional
    public Optional<MaintenanceTask> handle(CreateMaintenanceTaskCommand command) {
        try {
            var maintenanceTask = new MaintenanceTask(command);
            var savedTask = maintenanceTaskRepository.save(maintenanceTask);
            return Optional.of(savedTask);
        } catch (Exception e) {
            throw new IllegalArgumentException("Error saving maintenance task: %s".formatted(e.getMessage()));
        }
    }
}

