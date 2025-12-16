package com.examen1.monitoring.interfaces.rest.resources;

import com.examen1.monitoring.domain.model.valueobjects.TaskPriority;
import com.examen1.monitoring.domain.model.valueobjects.TaskState;

import java.time.LocalDate;

/**
 * Maintenance Task Resource
 * <p>
 * Resource representing a maintenance task in REST API responses.
 * This resource excludes audit fields (createdAt, updatedAt) as per requirements.
 * </p>
 *
 * @param id the maintenance task ID
 * @param vehicleCode the vehicle code as a string (UUID)
 * @param parameter the parameter name
 * @param description the task description
 * @param priority the task priority
 * @param dueDate the due date for the task
 * @param state the task state
 * @author [Your Name]
 */
public record MaintenanceTaskResource(
        Long id,
        String vehicleCode,
        String parameter,
        String description,
        TaskPriority priority,
        LocalDate dueDate,
        TaskState state
) {
}

