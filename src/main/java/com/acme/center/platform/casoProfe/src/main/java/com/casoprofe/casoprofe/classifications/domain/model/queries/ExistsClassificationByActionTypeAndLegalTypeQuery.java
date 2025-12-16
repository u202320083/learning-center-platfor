package com.casoprofe.casoprofe.classifications.domain.model.queries;

/**
 * Query to check if a classification exists with the given actionType and legalType.
 * @param actionType The action type.
 * @param legalType The legal type.
 * @summary
 * This query is used to validate if a classification exists with a specific combination
 * of actionType and legalType.
 * @since 1.0
 */
public record ExistsClassificationByActionTypeAndLegalTypeQuery(
    String actionType,
    String legalType
) {
    /**
     * Constructor with validation.
     * @param actionType The action type
     * @param legalType The legal type
     * @throws IllegalArgumentException if any parameter is invalid
     */
    public ExistsClassificationByActionTypeAndLegalTypeQuery {
        if (actionType == null || actionType.isBlank()) {
            throw new IllegalArgumentException("actionType cannot be null or blank");
        }
        if (legalType == null || legalType.isBlank()) {
            throw new IllegalArgumentException("legalType cannot be null or blank");
        }
    }
}

