package com.casoprofe.casoprofe.shared.domain.model.valueobjects;

import jakarta.persistence.Embeddable;
import java.util.UUID;

/**
 * Value object representing the medicine identifier.
 * @summary
 * This value object is used to represent the medicine identifier. It is an embeddable object 
 * that validates that the provided string is a valid UUID version 4.
 * It is a shared business identifier used across multiple bounded contexts (Claims and Reviews).
 * It throws an IllegalArgumentException if the medicine id is null, blank, or not a valid UUID.
 * @param medicineId The medicine identifier as a UUID string. It cannot be null, blank, or invalid.
 * @see IllegalArgumentException
 * @since 1.0
 */
@Embeddable
public record MedicineId(String medicineId) {
    /**
     * Constructor with validation
     * @param medicineId The medicine identifier as a UUID string
     * @throws IllegalArgumentException if medicineId is null, blank, or not a valid UUID
     */
    public MedicineId {
        if (medicineId == null || medicineId.isBlank()) {
            throw new IllegalArgumentException("Medicine id cannot be null or blank");
        }
        try {
            // Validate that it's a valid UUID
            UUID.fromString(medicineId);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Medicine id must be a valid UUID", e);
        }
    }
}

