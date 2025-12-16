package com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.interfaces.rest.transform;

import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.domain.model.aggregates.FailureReport;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.interfaces.rest.resources.FailureReportResource;

/**
 * Assembler to convert a FailureReport entity to a FailureReportResource.
 */
public class FailureReportResourceFromEntityAssembler {
    /**
     * Converts a FailureReport entity to a FailureReportResource.
     * <p>
     * Note: This method excludes audit attributes (createdAt, updatedAt) from the response
     * as specified in the exam requirements.
     * </p>
     *
     * @param entity The {@link FailureReport} entity to convert.
     * @return The {@link FailureReportResource} resource that results from the conversion.
     */
    public static FailureReportResource toResourceFromEntity(FailureReport entity) {
        return new FailureReportResource(
                entity.getId(),
                entity.getAssetCodeAsString(),
                entity.getInfrastructureType(),
                entity.getFailureType(),
                entity.getReportedImpactValue(),
                entity.getState().toString(),
                entity.getReportedAt(),
                entity.getResolvedAt()
        );
    }
}

