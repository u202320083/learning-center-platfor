package com.casoprofe.probando2.analytics.interfaces.rest.transform;

import com.casoprofe.probando2.analytics.domain.model.aggregates.EfficiencyRecord;
import com.casoprofe.probando2.analytics.interfaces.rest.resources.EfficiencyRecordResource;

/**
 * Efficiency Record Resource From Entity Assembler
 * <p>
 * Assembler to convert EfficiencyRecord entity to EfficiencyRecordResource.
 * </p>
 *
 * @author Carlos Flores
 */
public class EfficiencyRecordResourceFromEntityAssembler {

    /**
     * Converts an EfficiencyRecord entity to an EfficiencyRecordResource
     *
     * @param entity the EfficiencyRecord entity
     * @return the EfficiencyRecordResource
     */
    public static EfficiencyRecordResource toResourceFromEntity(EfficiencyRecord entity) {
        return new EfficiencyRecordResource(
                entity.getId(),
                entity.getFirstStudentBusVinAsString(),
                entity.getFuelTankType(),
                entity.getAverageKmPerGallon(),
                entity.getCalculatedAt()
        );
    }
}

