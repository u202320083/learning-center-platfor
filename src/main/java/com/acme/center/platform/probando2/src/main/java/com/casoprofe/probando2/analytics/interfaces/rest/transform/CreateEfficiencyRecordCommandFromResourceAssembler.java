package com.casoprofe.probando2.analytics.interfaces.rest.transform;

import com.casoprofe.probando2.analytics.domain.model.commands.CreateEfficiencyRecordCommand;
import com.casoprofe.probando2.analytics.interfaces.rest.resources.CreateEfficiencyRecordResource;

/**
 * Create Efficiency Record Command From Resource Assembler
 * <p>
 * Assembler to convert CreateEfficiencyRecordResource to CreateEfficiencyRecordCommand.
 * </p>
 *
 * @author Carlos Flores
 */
public class CreateEfficiencyRecordCommandFromResourceAssembler {

    /**
     * Converts a CreateEfficiencyRecordResource to a CreateEfficiencyRecordCommand
     *
     * @param resource the CreateEfficiencyRecordResource
     * @return the CreateEfficiencyRecordCommand
     */
    public static CreateEfficiencyRecordCommand toCommandFromResource(CreateEfficiencyRecordResource resource) {
        return new CreateEfficiencyRecordCommand(
                resource.firstStudentBusVin(),
                resource.fuelTankType(),
                resource.averageKmPerGallon(),
                resource.calculatedAt()
        );
    }
}

