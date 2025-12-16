package com.examen1.monitoring.domain.model.commands;


import com.examen1.monitoring.domain.model.valueobjects.TaskPriority;
import com.examen1.monitoring.domain.model.valueobjects.TaskState;

import java.time.LocalDate;

/**
 * Command to create a maintenance task
 * <p>
 * This command is used to create a new maintenance task with the specified parameters.
 * </p>
 *
 * @param vehicleCode the vehicle code (UUID string). Cannot be null or blank, must be a valid UUID
 * @param parameter the parameter name (e.g., rail_alignment, gauge_width).
 *                  Cannot be null or blank
 * @param description the task description. Cannot be null or blank
 * @param priority the task priority. Cannot be null
 * @param dueDate the due date for the task. Cannot be null
 * @param state the initial task state. Cannot be null
 * @author [Your Name]
 */
public record CreateMaintenanceTaskCommand(
        String vehicleCode,
        String parameter,
        String description,
        TaskPriority priority,
        LocalDate dueDate,
        TaskState state
) {
    /**
     * Constructor with validation
     *
     * @param vehicleCode the vehicle code
     * @param parameter the parameter name
     * @param description the task description
     * @param priority the task priority
     * @param dueDate the due date
     * @param state the initial task state
     * @throws IllegalArgumentException if vehicleCode is null or blank
     * @throws IllegalArgumentException if parameter is null or blank
     * @throws IllegalArgumentException if description is null or blank
     * @throws IllegalArgumentException if priority is null
     * @throws IllegalArgumentException if dueDate is null
     * @throws IllegalArgumentException if state is null
     */
    public CreateMaintenanceTaskCommand {
        if (vehicleCode == null || vehicleCode.isBlank()) {
            throw new IllegalArgumentException("vehicleCode cannot be null or blank");
        }
        if (parameter == null || parameter.isBlank()) {
            throw new IllegalArgumentException("parameter cannot be null or blank");
        }
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("description cannot be null or blank");
        }
        if (priority == null) {
            throw new IllegalArgumentException("priority cannot be null");
        }
        if (dueDate == null) {
            throw new IllegalArgumentException("dueDate cannot be null");
        }
        if (state == null) {
            throw new IllegalArgumentException("state cannot be null");
        }
    }
}

