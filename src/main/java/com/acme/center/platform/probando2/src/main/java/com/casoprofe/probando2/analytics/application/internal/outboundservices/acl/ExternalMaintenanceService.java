package com.casoprofe.probando2.analytics.application.internal.outboundservices.acl;

import com.casoprofe.probando2.maintenance.interfaces.acl.MaintenanceContextFacade;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * External Maintenance Service
 * <p>
 * Anti-Corruption Layer service that consumes capabilities from the maintenance bounded context.
 * This service provides a clean interface for the analytics context to query thresholds
 * without directly depending on the maintenance domain model.
 * </p>
 *
 * @author Carlos Flores
 */
@Service
public class ExternalMaintenanceService {

    private final MaintenanceContextFacade maintenanceContextFacade;

    /**
     * Constructor
     *
     * @param maintenanceContextFacade the maintenance context facade
     */
    public ExternalMaintenanceService(MaintenanceContextFacade maintenanceContextFacade) {
        this.maintenanceContextFacade = maintenanceContextFacade;
    }

    /**
     * Fetches threshold values by fuel tank type
     *
     * @param fuelTankType the fuel tank type (A, B, C, or D)
     * @return an Optional containing an array with [minAverage, maxAverage] if found
     */
    public Optional<Double[]> fetchThresholdValues(String fuelTankType) {
        return maintenanceContextFacade.fetchThresholdValues(fuelTankType);
    }
}

