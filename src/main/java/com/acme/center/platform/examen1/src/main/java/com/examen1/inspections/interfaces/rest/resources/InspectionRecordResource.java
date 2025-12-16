package com.examen1.inspections.interfaces.rest.resources;


import com.examen1.inspections.domain.model.valueobjects.InspectionState;

import java.time.LocalDateTime;

/**
 * Inspection Record Resource
 * <p>
 * Resource representing an inspection record in REST API responses.
 * This resource excludes audit fields (createdAt, updatedAt) as per requirements.
 * </p>
 *
 * @param id the inspection record ID
 * @param vehicleCode the vehicle code as a string (UUID)
 * @param infrastructureType the type of infrastructure
 * @param parameter the parameter name
 * @param measuredValue the measured value
 * @param state the inspection state
 * @param inspectedAt the date and time when the inspection was performed
 * @author [Your Name]
 */
public record InspectionRecordResource(
        Long id,
        String vehicleCode,
        String infrastructureType,
        String parameter,
        Double measuredValue,
        InspectionState state,
        LocalDateTime inspectedAt
) {
}

