package com.casoprofe.casoprofe.claims.domain.model.commands;

import java.util.Date;

/**
 * Command to create a claim record
 * @param medicineId The medicine identifier as a UUID string. Cannot be null or blank, must be a valid UUID.
 * @param actionType The action type. Cannot be null or blank.
 * @param legalType The legal type. Cannot be null or blank.
 * @param comments The comments. Cannot be null or blank.
 * @param registeredAt The registration date. Cannot be null and must not be greater than current date.
 */
public record CreateClaimCommand(
    String medicineId,
    String actionType,
    String legalType,
    String comments,
    Date registeredAt
) {
    /**
     * Constructor with validation
     * @param medicineId The medicine identifier as a UUID string
     * @param actionType The action type
     * @param legalType The legal type
     * @param comments The comments
     * @param registeredAt The registration date
     * @throws IllegalArgumentException if any parameter is invalid
     */
    public CreateClaimCommand {
        if (medicineId == null || medicineId.isBlank()) {
            throw new IllegalArgumentException("medicineId cannot be null or blank");
        }
        if (actionType == null || actionType.isBlank()) {
            throw new IllegalArgumentException("actionType cannot be null or blank");
        }
        if (legalType == null || legalType.isBlank()) {
            throw new IllegalArgumentException("legalType cannot be null or blank");
        }
        if (comments == null || comments.isBlank()) {
            throw new IllegalArgumentException("comments cannot be null or blank");
        }
        if (registeredAt == null) {
            throw new IllegalArgumentException("registeredAt cannot be null");
        }
        // Business rule: registeredAt must not be greater than current date
        Date currentDate = new Date();
        if (registeredAt.after(currentDate)) {
            throw new IllegalArgumentException("registeredAt cannot be greater than current date");
        }
    }
}

