package com.casoprofe.probando2.analytics.interfaces.rest.resources;

import java.util.Date;

/**
 * Efficiency Record Resource
 * <p>
 * Resource representing an efficiency record in REST API responses.
 * This resource excludes audit fields (createdAt, updatedAt) as per requirements.
 * </p>
 *
 * @param id the efficiency record ID
 * @param firstStudentBusVin the bus VIN as a string (UUID)
 * @param fuelTankType the fuel tank type
 * @param averageKmPerGallon the average kilometers per gallon
 * @param calculatedAt the date when the record was calculated
 * @author Carlos Flores
 */
public record EfficiencyRecordResource(
        Long id,
        String firstStudentBusVin,
        String fuelTankType,
        Double averageKmPerGallon,
        Date calculatedAt
) {
}

