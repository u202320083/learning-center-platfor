package com.examen1.inspections.domain.model.commands;

import java.time.LocalDateTime;

public record CreateInspectionRecordCommand(
        String vehicleCode,
        String infrastructureType,
        String parameter,
        Double measuredValue,
        LocalDateTime inspectedAt
) {
    /**
     * Constructor with validation
     *
     * @param vehicleCode the vehicle code
     * @param infrastructureType the infrastructure type
     * @param parameter the parameter name
     * @param measuredValue the measured value
     * @param inspectedAt the inspection date and time
     * @throws IllegalArgumentException if vehicleCode is null or blank
     * @throws IllegalArgumentException if infrastructureType is null or blank
     * @throws IllegalArgumentException if parameter is null or blank
     * @throws IllegalArgumentException if measuredValue is null
     * @throws IllegalArgumentException if inspectedAt is null or greater than current date
     */
    public CreateInspectionRecordCommand {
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