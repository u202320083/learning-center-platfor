package com.casoprofe.probando2.maintenance.interfaces.acl;

import java.util.Optional;

/**
 * Maintenance Context Facade
 * <p>
 * Anti-Corruption Layer facade that exposes maintenance capabilities to other bounded contexts.
 * This facade provides a clean interface for other contexts to query thresholds and create issues
 * without directly depending on the maintenance domain model.
 * </p>
 *
 * @author Carlos Flores
 */
public interface MaintenanceContextFacade {

    /**
     * Fetches threshold values by fuel tank type
     * <p>
     * Returns the minimum and maximum acceptable values for a specific fuel tank type.
     * This is used by analytics context to validate efficiency records against thresholds.
     * </p>
     *
     * @param fuelTankType the fuel tank type (A, B, C, or D)
     * @return an Optional containing an array with [minAverage, maxAverage] if found, empty otherwise
     */
    Optional<Double[]> fetchThresholdValues(String fuelTankType);

    /**
     * Creates an issue for a bus
     * <p>
     * Creates a FUEL_EFFICIENCY issue for the specified bus VIN.
     * This is called when an efficiency record is beyond the threshold.
     * </p>
     *
     * @param firstStudentBusVin the bus VIN
     */
    void createFuelEfficiencyIssue(String firstStudentBusVin);
}

