package com.casoprofe.probando2.analytics.interfaces.rest.resources;

import java.util.Date;

/**
 * Create Efficiency Record Resource
 * <p>
 * Resource representing the request body for creating a new efficiency record.
 * </p>
 *
 * @param firstStudentBusVin the bus VIN (UUID string). Cannot be null or blank
 * @param fuelTankType the fuel tank type (A, B, C, or D). Cannot be null or blank
 * @param averageKmPerGallon the average kilometers per gallon. Cannot be null, must be positive
 * @param calculatedAt the date when the record was calculated. Cannot be null, must not be greater than current date
 * @author Carlos Flores
 */
public record CreateEfficiencyRecordResource(
        String firstStudentBusVin,
        String fuelTankType,
        Double averageKmPerGallon,
        Date calculatedAt
) {
}

