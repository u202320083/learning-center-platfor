package com.casoprofe.casoprofe.claims.domain.exceptions;

/**
 * Exception thrown when attempting to create a duplicate claim.
 * @summary
 * This exception is thrown when trying to register a claim record with the same
 * combination of medicineId, actionType, and legalType that already exists in the database.
 * @see RuntimeException
 * @since 1.0
 */
public class DuplicateClaimException extends RuntimeException {
    /**
     * Constructor for the exception.
     * @param medicineId The medicine identifier
     * @param actionType The action type
     * @param legalType The legal type
     */
    public DuplicateClaimException(String medicineId, String actionType, String legalType) {
        super(String.format(
            "A claim with medicineId '%s', actionType '%s', and legalType '%s' already exists.",
            medicineId, actionType, legalType
        ));
    }
}

