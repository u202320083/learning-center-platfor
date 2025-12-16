package com.examen1.inspections.interfaces.rest.resources;

import java.time.LocalDateTime;

/**
 * Create Inspection Record Resource
 * <p>
 * Resource representing the request body for creating a new inspection record.
 * </p>
 *
 * @param vehicleCode the vehicle code (UUID string). Cannot be null or blank
 * @param infrastructureType the type of infrastructure (e.g., TRACK, SWITCH, BRIDGE).
 *                          Cannot be null or blank
 * @param parameter the parameter name (e.g., rail_alignment, gauge_width).
 *                  Cannot be null or blank
 * @param measuredValue the measured value. Cannot be null
 * @param inspectedAt the date and time when the inspection was performed.
 *                    Cannot be null and must not be greater than the current date
 * @author [Your Name]
 */
public record CreateInspectionRecordResource(
        String vehicleCode,
        String infrastructureType,
        String parameter,
        Double measuredValue,
        LocalDateTime inspectedAt
) {
    /**
     * Validates the resource
     *
     * @throws IllegalArgumentException if vehicleCode is null or blank
     * @throws IllegalArgumentException if infrastructureType is null or blank
     * @throws IllegalArgumentException if parameter is null or blank
     * @throws IllegalArgumentException if measuredValue is null
     * @throws IllegalArgumentException if inspectedAt is null or greater than current date
     */
    public CreateInspectionRecordResource {
        if (vehicleCode == null || vehicleCode.isBlank()) {
            throw new IllegalArgumentException("vehicleCode cannot be null or blank");
        }
        if (infrastructureType == null || infrastructureType.isBlank()) {
            throw new IllegalArgumentException("infrastructureType cannot be null or blank");
        }
        if (parameter == null || parameter.isBlank()) {
            throw new IllegalArgumentException("parameter cannot be null or blank");
        }
        if (measuredValue == null) {
            throw new IllegalArgumentException("measuredValue cannot be null");
        }
        if (inspectedAt == null) {
            throw new IllegalArgumentException("inspectedAt cannot be null");
        }
        if (inspectedAt.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("inspectedAt cannot be greater than the current date");
        }
    }
}

