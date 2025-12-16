package com.casoprofe.casoprofe.claims.domain.model.queries;

/**
 * Query to check if a claim exists with the same medicineId, actionType, and legalType.
 * @param medicineId The medicine identifier as a UUID string.
 * @param actionType The action type.
 * @param legalType The legal type.
 * @summary
 * This query is used to validate the business rule that prevents duplicate claims
 * with the same combination of medicineId, actionType, and legalType.
 * @since 1.0
 */
public record ExistsClaimByMedicineIdAndActionTypeAndLegalTypeQuery(
    String medicineId,
    String actionType,
    String legalType
) {
    /**
     * Constructor with validation.
     * @param medicineId The medicine identifier as a UUID string
     * @param actionType The action type
     * @param legalType The legal type
     * @throws IllegalArgumentException if any parameter is invalid
     */
    public ExistsClaimByMedicineIdAndActionTypeAndLegalTypeQuery {
        if (medicineId == null || medicineId.isBlank()) {
            throw new IllegalArgumentException("medicineId cannot be null or blank");
        }
        if (actionType == null || actionType.isBlank()) {
            throw new IllegalArgumentException("actionType cannot be null or blank");
        }
        if (legalType == null || legalType.isBlank()) {
            throw new IllegalArgumentException("legalType cannot be null or blank");
        }
    }
}

