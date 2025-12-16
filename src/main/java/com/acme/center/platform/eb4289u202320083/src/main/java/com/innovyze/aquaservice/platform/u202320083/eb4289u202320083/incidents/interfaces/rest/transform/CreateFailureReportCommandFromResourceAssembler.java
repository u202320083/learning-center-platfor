package com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.interfaces.rest.transform;

import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.domain.model.commands.CreateFailureReportCommand;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.interfaces.rest.resources.CreateFailureReportResource;

/**
 * Assembler to convert a CreateFailureReportResource to a CreateFailureReportCommand.
 */
public class CreateFailureReportCommandFromResourceAssembler {
    /**
     * Converts a CreateFailureReportResource to a CreateFailureReportCommand.
     *
     * @param resource The {@link CreateFailureReportResource} resource to convert.
     * @return The {@link CreateFailureReportCommand} command that results from the conversion.
     */
    public static CreateFailureReportCommand toCommandFromResource(CreateFailureReportResource resource) {
        return new CreateFailureReportCommand(
                resource.assetCode(),
                resource.infrastructureType(),
                resource.failureType(),
                resource.reportedImpactValue(),
                resource.reportedAt(),
                resource.resolvedAt()
        );
    }
}

