package com.examen1.inspections.interfaces.rest.transform;


import com.examen1.inspections.domain.model.aggregate.InspectionRecord;
import com.examen1.inspections.interfaces.rest.resources.InspectionRecordResource;

/**
 * Assembler to convert an InspectionRecord entity to an InspectionRecordResource
 * <p>
 * This assembler follows the Assembler pattern for object mapping between domain entities
 * and REST API resources.
 * </p>
 *
 * @author [Your Name]
 */
public class InspectionRecordResourceFromEntityAssembler {
    /**
     * Converts an InspectionRecord entity to an InspectionRecordResource
     * <p>
     * This method excludes audit fields (createdAt, updatedAt) as per requirements.
     * </p>
     *
     * @param entity the InspectionRecord entity to convert
     * @return the InspectionRecordResource resource that results from the conversion
     */
    public static InspectionRecordResource toResourceFromEntity(InspectionRecord entity) {
        return new InspectionRecordResource(
                entity.getId(),
                entity.getVehicleCodeAsString(),
                entity.getInfrastructureType(),
                entity.getParameter(),
                entity.getMeasuredValue(),
                entity.getState(),
                entity.getInspectedAt()
        );
    }
}

