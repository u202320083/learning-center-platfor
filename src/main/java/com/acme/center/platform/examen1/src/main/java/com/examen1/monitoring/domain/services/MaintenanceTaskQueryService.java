package com.examen1.monitoring.domain.services;


import com.examen1.monitoring.domain.model.aggregates.MaintenanceTask;
import com.examen1.monitoring.domain.model.queries.GetAllMaintenanceTasksQuery;
import com.examen1.monitoring.domain.model.queries.GetMaintenanceTaskByIdQuery;

import java.util.List;
import java.util.Optional;

/**
 * Maintenance Task Query Service
 * <p>
 * Interface for querying maintenance tasks.
 * </p>
 *
 * @author [Your Name]
 */
public interface MaintenanceTaskQueryService {
    /**
     * Handles the get maintenance task by ID query
     *
     * @param query the query containing the maintenance task ID
     * @return an Optional containing the maintenance task if found
     */
    Optional<MaintenanceTask> handle(GetMaintenanceTaskByIdQuery query);

    /**
     * Handles the get all maintenance tasks query
     *
     * @param query the query to get all maintenance tasks
     * @return a list of all maintenance tasks
     */
    List<MaintenanceTask> handle(GetAllMaintenanceTasksQuery query);

}

