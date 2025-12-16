package com.casoprofe.probando2.analytics.domain.model.commands;

import java.util.Date;

/**
 * Command to create an efficiency record
 * <p>
 * This command is used to create a new efficiency record with the specified parameters.
 * </p>
 *
 * @param firstStudentBusVin the bus VIN (UUID string). Cannot be null or blank, must be a valid UUID
 * @param fuelTankType the fuel tank type (A, B, C, or D). Cannot be null or blank
 * @param averageKmPerGallon the average kilometers per gallon. Cannot be null, must be positive
 * @param calculatedAt the date when the record was calculated. Cannot be null, must not be greater than current date
 * @author Carlos Flores
 */
public record CreateEfficiencyRecordCommand(
        String firstStudentBusVin,
        String fuelTankType,
        Double averageKmPerGallon,
        Date calculatedAt
) {
    /**
     * Constructor with validation
     *
     * @throws IllegalArgumentException if firstStudentBusVin is null or blank
     * @throws IllegalArgumentException if fuelTankType is null, blank, or not a valid type (A, B, C, D)
     * @throws IllegalArgumentException if averageKmPerGallon is null or not positive
     * @throws IllegalArgumentException if calculatedAt is null or greater than current date
     */
    public CreateEfficiencyRecordCommand {
        if (firstStudentBusVin == null || firstStudentBusVin.isBlank()) {
            throw new IllegalArgumentException("firstStudentBusVin cannot be null or blank");
        }
        if (fuelTankType == null || fuelTankType.isBlank()) {
            throw new IllegalArgumentException("fuelTankType cannot be null or blank");
        }
        if (fuelTankType.length() != 1 || !Character.isUpperCase(fuelTankType.charAt(0))) {
            throw new IllegalArgumentException("fuelTankType must be a single uppercase alphabetic character");
        }
        if (!fuelTankType.matches("[A-D]")) {
            throw new IllegalArgumentException("fuelTankType must be A, B, C, or D");
        }
        if (averageKmPerGallon == null) {
            throw new IllegalArgumentException("averageKmPerGallon cannot be null");
        }
        if (averageKmPerGallon <= 0) {
            throw new IllegalArgumentException("averageKmPerGallon must be positive");
        }
        if (calculatedAt == null) {
            throw new IllegalArgumentException("calculatedAt cannot be null");
        }
        if (calculatedAt.after(new Date())) {
            throw new IllegalArgumentException("calculatedAt cannot be greater than the current date");
        }
    }
}

