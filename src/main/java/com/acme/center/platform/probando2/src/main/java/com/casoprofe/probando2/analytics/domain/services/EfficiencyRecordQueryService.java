package com.casoprofe.probando2.analytics.domain.services;

import com.casoprofe.probando2.analytics.domain.model.queries.ExistsEfficiencyRecordByVinAndDateQuery;

/**
 * Efficiency Record Query Service Interface
 * <p>
 * Service interface for querying efficiency records.
 * </p>
 *
 * @author Carlos Flores
 */
public interface EfficiencyRecordQueryService {

    /**
     * Handles the exists efficiency record by VIN and date query
     *
     * @param query the query
     * @return true if an efficiency record exists for the given VIN and date
     */
    boolean handle(ExistsEfficiencyRecordByVinAndDateQuery query);
}

