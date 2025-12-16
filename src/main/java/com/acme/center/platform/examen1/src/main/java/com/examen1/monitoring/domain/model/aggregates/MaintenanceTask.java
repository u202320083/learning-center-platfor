package com.examen1.monitoring.domain.model.aggregates;

import com.examen1.monitoring.domain.model.commands.CreateMaintenanceTaskCommand;
import com.examen1.monitoring.domain.model.valueobjects.TaskPriority;
import com.examen1.monitoring.domain.model.valueobjects.TaskState;
import com.examen1.shared.domain.model.aggregates.AuditableAbstractAggregateRoot;
import com.examen1.shared.domain.model.valueobjects.VehicleCode;
import jakarta.persistence.*;
import lombok.Getter;

import java.time.LocalDate;

/**
 * Maintenance Task Aggregate Root
 * <p>
 * Represents a maintenance task that needs to be performed on infrastructure
 * based on inspection records that detected values outside acceptable ranges.
 * </p>
 *
 * @author [Your Name]
 */
@Entity
@Getter
public class MaintenanceTask extends AuditableAbstractAggregateRoot<MaintenanceTask> {

    @Embedded
    @Column(name = "vehicle_code", nullable = false)
    private VehicleCode vehicleCode;

    @Column(nullable = false)
    private String parameter;

    @Column(nullable = false)
    private String description;

    @Enumerated(EnumType.ORDINAL)
    @Column(nullable = false)
    private TaskPriority priority;

    @Column(nullable = false)
    private LocalDate dueDate;

    @Enumerated(EnumType.ORDINAL)
    @Column(nullable = false)
    private TaskState state;

    /**
     * Default constructor
     */
    public MaintenanceTask() {
    }

    /**
     * Constructor with a CreateMaintenanceTaskCommand
     * <p>
     * Creates a maintenance task from the command. The command already contains all validations.
     * </p>
     *
     * @param command the command to create the maintenance task
     * @see CreateMaintenanceTaskCommand
     */
    public MaintenanceTask(CreateMaintenanceTaskCommand command) {
        this.vehicleCode = new VehicleCode(command.vehicleCode());
        this.parameter = command.parameter();
        this.description = command.description();
        this.priority = command.priority();
        this.dueDate = command.dueDate();
        this.state = command.state();
    }

    /**
     * Gets the vehicle code as a string
     *
     * @return the vehicle code as a string
     */
    public String getVehicleCodeAsString() {
        return vehicleCode.vehicleCode();
    }
}

