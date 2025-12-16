package com.casoprofe.probando2.maintenance.application.internal.queryservices;

import com.casoprofe.probando2.maintenance.domain.model.aggregates.Threshold;
import com.casoprofe.probando2.maintenance.domain.model.queries.GetThresholdByFuelTankTypeQuery;
import com.casoprofe.probando2.maintenance.domain.services.ThresholdQueryService;
import com.casoprofe.probando2.maintenance.infrastructure.persistence.jpa.repositories.ThresholdRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Threshold Query Service Implementation
 * <p>
 * Implementation of {@link ThresholdQueryService} to handle threshold queries.
 * </p>
 *
 * @author Carlos Flores
 */
@Service
public class ThresholdQueryServiceImpl implements ThresholdQueryService {

    private final ThresholdRepository thresholdRepository;

    /**
     * Constructor
     *
     * @param thresholdRepository the threshold repository
     */
    public ThresholdQueryServiceImpl(ThresholdRepository thresholdRepository) {
        this.thresholdRepository = thresholdRepository;
    }

    /**
     * Handles the get threshold by fuel tank type query
     *
     * @param query the query containing the fuel tank type
     * @return an Optional containing the threshold if found
     */
    @Override
    public Optional<Threshold> handle(GetThresholdByFuelTankTypeQuery query) {
        return thresholdRepository.findByFuelTankType(query.fuelTankType());
    }
}

