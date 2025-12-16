package com.casoprofe.casoprofe.claims.interfaces.rest.resources;

import java.util.Date;

/**
 * Create claim resource.
 * @summary
 * This resource represents the data required to create a new claim record.
 * @since 1.0
 */
public record CreateClaimResource(
    String medicineId,
    String actionType,
    String legalType,
    String comments,
    Date registeredAt
) {
    /**
     * Validates the resource.
     * @throws IllegalArgumentException if any of the fields is null or blank.
     */
    public CreateClaimResource {
        if (medicineId == null || medicineId.isBlank()) {
            throw new IllegalArgumentException("Medicine id is required");
        }
        if (actionType == null || actionType.isBlank()) {
            throw new IllegalArgumentException("Action type is required");
        }
        if (legalType == null || legalType.isBlank()) {
            throw new IllegalArgumentException("Legal type is required");
        }
        if (comments == null || comments.isBlank()) {
            throw new IllegalArgumentException("Comments is required");
        }
        if (registeredAt == null) {
            throw new IllegalArgumentException("Registered at is required");
        }
    }
}

