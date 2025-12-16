package com.casoprofe.probando2.maintenance.domain.model.queries;

/**
 * Query to get a threshold by fuel tank type
 *
 * @param fuelTankType the fuel tank type (A, B, C, or D)
 * @author Carlos Flores
 */
public record GetThresholdByFuelTankTypeQuery(String fuelTankType) {
}

