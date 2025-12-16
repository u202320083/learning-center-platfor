package com.examen1.inspections.interfaces.rest.transform;


import com.examen1.inspections.domain.model.commands.CreateInspectionRecordCommand;
import com.examen1.inspections.interfaces.rest.resources.CreateInspectionRecordResource;

/**
 * Assembler to convert a CreateInspectionRecordResource to a CreateInspectionRecordCommand
 * <p>
 * This assembler follows the Assembler pattern for object mapping between REST API resources
 * and domain commands.
 * </p>
 *
 * @author [Your Name]
 */
public class CreateInspectionRecordCommandFromResourceAssembler {
    /**
     * Converts a CreateInspectionRecordResource to a CreateInspectionRecordCommand
     *
     * @param resource the CreateInspectionRecordResource resource to convert
     * @return the CreateInspectionRecordCommand command that results from the conversion
     */
    public static CreateInspectionRecordCommand toCommandFromResource(CreateInspectionRecordResource resource) {
        return new CreateInspectionRecordCommand(
                resource.vehicleCode(),
                resource.infrastructureType(),
                resource.parameter(),
                resource.measuredValue(),
                resource.inspectedAt()
        );
    }
}

