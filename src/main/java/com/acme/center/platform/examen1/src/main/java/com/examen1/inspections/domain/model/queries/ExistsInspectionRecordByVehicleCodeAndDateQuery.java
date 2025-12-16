package com.examen1.inspections.domain.model.queries;


import com.examen1.shared.domain.model.valueobjects.VehicleCode;

import java.time.LocalDate;

/**
 * Query to check if an inspection record exists by vehicle code and date
 * <p>
 * This query is used to verify if an inspection record with the same vehicle code
 * already exists for the same day. This enforces the business rule that no two inspection
 * records can have the same vehicleCode on the same day.
 * </p>
 *
 * @param vehicleCode the vehicle code. Cannot be null
 * @param date the date to check. Cannot be null
 * @author [Your Name]
 */
public record ExistsInspectionRecordByVehicleCodeAndDateQuery(VehicleCode vehicleCode, LocalDate date) {
    /**
     * Constructor with validation
     *
     * @param vehicleCode the vehicle code
     * @param date the date
     * @throws IllegalArgumentException if vehicleCode is null
     * @throws IllegalArgumentException if date is null
     */
    public ExistsInspectionRecordByVehicleCodeAndDateQuery {
        if (vehicleCode == null) {
            throw new IllegalArgumentException("vehicleCode cannot be null");
        }
        if (date == null) {
            throw new IllegalArgumentException("date cannot be null");
        }
    }
}

