package com.casoprofe.casoprofe.claims.interfaces.rest.transform;

import com.casoprofe.casoprofe.claims.domain.model.aggregates.Claim;
import com.casoprofe.casoprofe.claims.interfaces.rest.resources.ClaimResource;

/**
 * Assembler to convert a Claim entity to a ClaimResource.
 * @summary
 * This assembler transforms the domain entity into a REST API resource.
 * Note: Audit attributes (createdAt, updatedAt) are NOT included in the resource as per requirements.
 * @since 1.0
 */
public class ClaimResourceFromEntityAssembler {
    /**
     * Converts a Claim entity to a ClaimResource.
     *
     * @param entity The {@link Claim} entity to convert.
     * @return The {@link ClaimResource} resource that results from the conversion.
     */
    public static ClaimResource toResourceFromEntity(Claim entity) {
        return new ClaimResource(
            entity.getId(),
            entity.getMedicineId().medicineId(),
            entity.getActionType(),
            entity.getLegalType(),
            entity.getComments(),
            entity.getRegisteredAt()
        );
    }
}

