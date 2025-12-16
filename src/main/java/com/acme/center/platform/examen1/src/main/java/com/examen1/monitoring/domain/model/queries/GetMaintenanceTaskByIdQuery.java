package com.examen1.monitoring.domain.model.queries;

/**
 * Query to get a maintenance task by ID
 * <p>
 * This query is used to retrieve a specific maintenance task by its ID.
 * </p>
 *
 * @param id the maintenance task ID. Cannot be null or less than 1
 * @author [Your Name]
 */
public record GetMaintenanceTaskByIdQuery(Long id) {
    /**
     * Constructor with validation
     *
     * @param id the maintenance task ID
     * @throws IllegalArgumentException if id is null or less than 1
     */
    public GetMaintenanceTaskByIdQuery {
        if (id == null || id < 1) {
            throw new IllegalArgumentException("id cannot be null or less than 1");
        }
    }
}

