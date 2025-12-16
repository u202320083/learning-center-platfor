package com.casoprofe.probando2.maintenance.domain.services;

import com.casoprofe.probando2.maintenance.domain.model.aggregates.Threshold;
import com.casoprofe.probando2.maintenance.domain.model.queries.GetThresholdByFuelTankTypeQuery;

import java.util.Optional;

/**
 * Threshold Query Service Interface
 * <p>
 * Service interface for querying thresholds.
 * </p>
 *
 * @author Carlos Flores
 */
public interface ThresholdQueryService {

    /**
     * Handles the get threshold by fuel tank type query
     *
     * @param query the query containing the fuel tank type
     * @return an Optional containing the threshold if found
     */
    Optional<Threshold> handle(GetThresholdByFuelTankTypeQuery query);
}

