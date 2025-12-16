package com.casoprofe.casoprofe.claims.domain.model.queries;

/**
 * Query to get claim by id.
 * @param claimId Claim id.
 * @summary
 * This query is used to retrieve a claim by its identifier.
 * @since 1.0
 */
public record GetClaimByIdQuery(Long claimId) {
    /**
     * Constructor.
     * @param claimId Claim id.
     *                Must be greater than 0.
     *                Must not be null.
     * @throws IllegalArgumentException If the claim ID is invalid.
     */
    public GetClaimByIdQuery {
        if (claimId == null || claimId <= 0) {
            throw new IllegalArgumentException("Claim id is required and must be greater than 0");
        }
    }
}

