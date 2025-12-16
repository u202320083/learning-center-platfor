package com.casoprofe.probando2.maintenance.domain.model.aggregates;

import com.casoprofe.probando2.shared.domain.model.aggregates.AuditableAbstractAggregateRoot;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Getter;

/**
 * Threshold Aggregate Root
 * <p>
 * Represents the fuel efficiency thresholds for different fuel tank types.
 * Each threshold defines the acceptable range (minAverage to maxAverage) for
 * average kilometers per gallon based on the fuel tank type.
 * </p>
 *
 * @author Carlos Flores
 */
@Getter
@Entity
public class Threshold extends AuditableAbstractAggregateRoot<Threshold> {

    @Column(nullable = false, length = 1)
    private String fuelTankType;

    @Column(nullable = false)
    private Double minAverage;

    @Column(nullable = false)
    private Double maxAverage;

    /**
     * Default constructor required by JPA
     */
    public Threshold() {
    }

    /**
     * Constructor with validation
     *
     * @param fuelTankType the fuel tank type (A, B, C, or D)
     * @param minAverage the minimum acceptable average km per gallon
     * @param maxAverage the maximum acceptable average km per gallon
     * @throws IllegalArgumentException if any validation fails
     */
    public Threshold(String fuelTankType, Double minAverage, Double maxAverage) {
        if (fuelTankType == null || fuelTankType.isBlank()) {
            throw new IllegalArgumentException("fuelTankType cannot be null or blank");
        }
        if (fuelTankType.length() != 1 || !Character.isUpperCase(fuelTankType.charAt(0))) {
            throw new IllegalArgumentException("fuelTankType must be a single uppercase alphabetic character");
        }
        if (minAverage == null) {
            throw new IllegalArgumentException("minAverage cannot be null");
        }
        if (minAverage <= 0) {
            throw new IllegalArgumentException("minAverage must be positive");
        }
        if (maxAverage == null) {
            throw new IllegalArgumentException("maxAverage cannot be null");
        }
        if (maxAverage <= 0) {
            throw new IllegalArgumentException("maxAverage must be positive");
        }
        if (minAverage > maxAverage) {
            throw new IllegalArgumentException("minAverage cannot be greater than maxAverage");
        }

        this.fuelTankType = fuelTankType;
        this.minAverage = minAverage;
        this.maxAverage = maxAverage;
    }

    /**
     * Checks if a given value is within the acceptable range
     *
     * @param averageKmPerGallon the value to check
     * @return true if the value is within range, false otherwise
     */
    public boolean isValueWithinRange(Double averageKmPerGallon) {
        if (averageKmPerGallon == null) {
            return false;
        }
        return averageKmPerGallon >= minAverage && averageKmPerGallon <= maxAverage;
    }
}
