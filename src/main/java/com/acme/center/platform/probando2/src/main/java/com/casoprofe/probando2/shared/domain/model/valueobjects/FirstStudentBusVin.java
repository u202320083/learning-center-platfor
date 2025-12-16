package com.casoprofe.probando2.shared.domain.model.valueobjects;

import jakarta.persistence.Embeddable;
import java.util.UUID;

/**
 * FirstStudentBusVin Value Object
 * <p>
 * Represents a Vehicle Identification Number (VIN) that uniquely identifies a bus
 * in the FIRSTstudent fleet. This is a business identifier used across multiple
 * bounded contexts (analytics and maintenance).
 * The VIN must be a valid UUID version 4.
 * </p>
 *
 * @param firstStudentBusVin the VIN as a UUID string. Cannot be null or blank, must be a valid UUID
 * @author Carlos Flores
 */
@Embeddable
public record FirstStudentBusVin(String firstStudentBusVin) {
    
    /**
     * Default constructor required by JPA
     */
    public FirstStudentBusVin() {
        this((String) null);
    }

    /**
     * Constructor with validation
     *
     * @param firstStudentBusVin the VIN as a UUID string
     * @throws IllegalArgumentException if firstStudentBusVin is null, blank, or not a valid UUID
     */
    public FirstStudentBusVin {
        if (firstStudentBusVin == null || firstStudentBusVin.isBlank()) {
            throw new IllegalArgumentException("FirstStudentBusVin cannot be null or blank");
        }
        try {
            UUID.fromString(firstStudentBusVin);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("FirstStudentBusVin must be a valid UUID", e);
        }
    }
}

