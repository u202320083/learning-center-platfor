package com.examen1.monitoring.application.internal.queryservices;

import com.examen1.monitoring.domain.model.aggregates.MaintenanceTask;
import com.examen1.monitoring.domain.model.queries.GetAllMaintenanceTasksQuery;
import com.examen1.monitoring.domain.model.queries.GetMaintenanceTaskByIdQuery;
import com.examen1.monitoring.domain.services.MaintenanceTaskQueryService;
import com.examen1.monitoring.infrastructure.persistence.jpa.repositories.MaintenanceTaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Implementation of the MaintenanceTaskQueryService interface
 * <p>
 * This class is responsible for handling queries related to the MaintenanceTask aggregate.
 * </p>
 *
 * @author [Your Name]
 */
@Service
public class MaintenanceTaskQueryServiceImpl implements MaintenanceTaskQueryService {
    private final MaintenanceTaskRepository maintenanceTaskRepository;

    /**
     * Constructor
     *
     * @param maintenanceTaskRepository the repository to be used by the class
     */
    public MaintenanceTaskQueryServiceImpl(MaintenanceTaskRepository maintenanceTaskRepository) {
        this.maintenanceTaskRepository = maintenanceTaskRepository;
    }

    /**
     * Handles the get maintenance task by ID query
     *
     * @param query the query containing the maintenance task ID
     * @return an Optional containing the maintenance task if found
     */
    @Override
    public Optional<MaintenanceTask> handle(GetMaintenanceTaskByIdQuery query) {
        return maintenanceTaskRepository.findById(query.id());
    }

    /**
     * Handles the get all maintenance tasks query
     *
     * @param query the query to get all maintenance tasks
     * @return a list of all maintenance tasks
     */
    @Override
    public List<MaintenanceTask> handle(GetAllMaintenanceTasksQuery query) {
        return maintenanceTaskRepository.findAll();
    }
}

