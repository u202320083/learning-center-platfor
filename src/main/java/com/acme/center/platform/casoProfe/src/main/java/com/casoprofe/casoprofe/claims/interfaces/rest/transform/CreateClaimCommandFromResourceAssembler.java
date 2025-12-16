package com.casoprofe.casoprofe.claims.interfaces.rest.transform;

import com.casoprofe.casoprofe.claims.domain.model.commands.CreateClaimCommand;
import com.casoprofe.casoprofe.claims.interfaces.rest.resources.CreateClaimResource;

/**
 * Assembler to convert a CreateClaimResource to a CreateClaimCommand.
 * @summary
 * This assembler transforms the REST API resource into a domain command.
 * The medicineId string will be validated as a UUID when creating the MedicineId value object.
 * @since 1.0
 */
public class CreateClaimCommandFromResourceAssembler {
    /**
     * Converts a CreateClaimResource to a CreateClaimCommand.
     *
     * @param resource The {@link CreateClaimResource} resource to convert.
     * @return The {@link CreateClaimCommand} command that results from the conversion.
     */
    public static CreateClaimCommand toCommandFromResource(CreateClaimResource resource) {
        return new CreateClaimCommand(
            resource.medicineId(),
            resource.actionType(),
            resource.legalType(),
            resource.comments(),
            resource.registeredAt()
        );
    }
}

