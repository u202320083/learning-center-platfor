package com.examen1.shared.domain.model.valueobjects;

import jakarta.persistence.Embeddable;

import java.util.UUID;

/**
 * Vehicle Code Value Object
 * <p>
 * Represents a vehicle code that identifies a specialized railway inspection or maintenance unit.
 * This is a business identifier used across multiple bounded contexts (inspections and monitoring).
 * The vehicle code must be a valid UUID version 4.
 * </p>
 *
 * @param vehicleCode the vehicle code as a UUID string. Cannot be null or blank, must be a valid UUID
 * @author [Your Name]
 */
@Embeddable
public record VehicleCode(String vehicleCode) {
    /**
     * Default constructor
     */
    public VehicleCode() {
        this(null);
    }

    /**
     * Constructor with validation
     *
     * @param vehicleCode the vehicle code as a UUID string
     * @throws IllegalArgumentException if vehicleCode is null, blank, or not a valid UUID
     */
    public VehicleCode {
        if (vehicleCode == null || vehicleCode.isBlank()) {
            throw new IllegalArgumentException("Vehicle code cannot be null or blank");
        }
        try {
            UUID.fromString(vehicleCode);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Vehicle code must be a valid UUID", e);
        }
    }
}

