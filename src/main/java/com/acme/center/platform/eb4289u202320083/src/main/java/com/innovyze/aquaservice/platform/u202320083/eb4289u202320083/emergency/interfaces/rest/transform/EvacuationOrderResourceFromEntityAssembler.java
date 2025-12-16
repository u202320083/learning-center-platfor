package com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.emergency.interfaces.rest.transform;

import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.emergency.domain.model.aggregates.EvacuationOrder;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.emergency.interfaces.rest.resources.EvacuationOrderResource;

/**
 * Assembler to convert an EvacuationOrder entity to an EvacuationOrderResource.
 */
public class EvacuationOrderResourceFromEntityAssembler {
    /**
     * Converts an EvacuationOrder entity to an EvacuationOrderResource.
     * <p>
     * Note: This method includes audit attributes (createdAt, updatedAt) in the response
     * as specified in the exam requirements for evacuation orders.
     * </p>
     *
     * @param entity The {@link EvacuationOrder} entity to convert.
     * @return The {@link EvacuationOrderResource} resource that results from the conversion.
     */
    public static EvacuationOrderResource toResourceFromEntity(EvacuationOrder entity) {
        return new EvacuationOrderResource(
                entity.getId(),
                entity.getAssetCodeAsString(),
                entity.getAffectedZones(),
                entity.getReason(),
                entity.getPriority().toString(),
                entity.getIssuedAt(),
                entity.getState().toString(),
                entity.getValidUntil(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}

