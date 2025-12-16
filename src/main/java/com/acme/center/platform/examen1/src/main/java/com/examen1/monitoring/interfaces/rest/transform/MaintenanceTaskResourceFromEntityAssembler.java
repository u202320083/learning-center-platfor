package com.examen1.monitoring.interfaces.rest.transform;


import com.examen1.monitoring.domain.model.aggregates.MaintenanceTask;
import com.examen1.monitoring.interfaces.rest.resources.MaintenanceTaskResource;

/**
 * Assembler to convert a MaintenanceTask entity to a MaintenanceTaskResource
 * <p>
 * This assembler follows the Assembler pattern for object mapping between domain entities
 * and REST API resources.
 * </p>
 *
 * @author [Your Name]
 */
public class MaintenanceTaskResourceFromEntityAssembler {
    /**
     * Converts a MaintenanceTask entity to a MaintenanceTaskResource
     * <p>
     * This method excludes audit fields (createdAt, updatedAt) as per requirements.
     * </p>
     *
     * @param entity the MaintenanceTask entity to convert
     * @return the MaintenanceTaskResource resource that results from the conversion
     */
    public static MaintenanceTaskResource toResourceFromEntity(MaintenanceTask entity) {
        return new MaintenanceTaskResource(
                entity.getId(),
                entity.getVehicleCodeAsString(),
                entity.getParameter(),
                entity.getDescription(),
                entity.getPriority(),
                entity.getDueDate(),
                entity.getState()
        );
    }
}

