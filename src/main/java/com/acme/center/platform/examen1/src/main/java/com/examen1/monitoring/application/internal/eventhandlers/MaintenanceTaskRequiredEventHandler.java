package com.examen1.monitoring.application.internal.eventhandlers;

import com.examen1.inspections.domain.model.events.MaintenanceTaskRequiredEvent;
import com.examen1.monitoring.domain.model.commands.CreateMaintenanceTaskCommand;
import com.examen1.monitoring.domain.model.valueobjects.TaskPriority;
import com.examen1.monitoring.domain.model.valueobjects.TaskState;
import com.examen1.monitoring.domain.services.MaintenanceTaskCommandService;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

/**
 * Event handler for the MaintenanceTaskRequiredEvent
 * <p>
 * This handler creates a maintenance task when an inspection record detects
 * a measured value outside the acceptable range.
 * </p>
 *
 * @author [Your Name]
 */
@Service
public class MaintenanceTaskRequiredEventHandler {
    private final MaintenanceTaskCommandService maintenanceTaskCommandService;

    /**
     * Constructor
     *
     * @param maintenanceTaskCommandService the maintenance task command service
     */
    public MaintenanceTaskRequiredEventHandler(MaintenanceTaskCommandService maintenanceTaskCommandService) {
        this.maintenanceTaskCommandService = maintenanceTaskCommandService;
    }

    /**
     * Handles the MaintenanceTaskRequiredEvent
     * <p>
     * Creates a maintenance task with:
     * - Priority: HIGH if deviation >10%, MEDIUM if ≤10%
     * - DueDate: inspectedAt + 3 days
     * - State: OPEN
     * </p>
     *
     * @param event the MaintenanceTaskRequiredEvent
     */
    @EventListener(MaintenanceTaskRequiredEventHandler.class)
    public void on(MaintenanceTaskRequiredEvent event) {
        // Calculate deviation percentage
        double range = event.getMaxAcceptableValue() - event.getMinAcceptableValue();
        double deviation = Math.abs(event.getMeasuredValue() < event.getMinAcceptableValue()
                ? event.getMeasuredValue() - event.getMinAcceptableValue()
                : event.getMeasuredValue() - event.getMaxAcceptableValue());
        double deviationPercentage = (deviation / range) * 100.0;

        // Determine priority based on deviation
        TaskPriority priority = deviationPercentage > 10.0 ? TaskPriority.HIGH : TaskPriority.MEDIUM;

        // Calculate due date (inspectedAt + 3 days)
        LocalDate dueDate = event.getInspectedAt().toLocalDate().plusDays(3);

        // Create description
        String description = String.format(
                "Maintenance required for parameter %s. Measured value: %.2f (acceptable range: %.2f - %.2f). Deviation: %.2f%%",
                event.getParameter(),
                event.getMeasuredValue(),
                event.getMinAcceptableValue(),
                event.getMaxAcceptableValue(),
                deviationPercentage
        );

        // Create maintenance task command
        var createCommand = new CreateMaintenanceTaskCommand(
                event.getVehicleCode().vehicleCode(),
                event.getParameter(),
                description,
                priority,
                dueDate,
                TaskState.OPEN
        );

        // Create and save the maintenance task
        maintenanceTaskCommandService.handle(createCommand);
    }
}

