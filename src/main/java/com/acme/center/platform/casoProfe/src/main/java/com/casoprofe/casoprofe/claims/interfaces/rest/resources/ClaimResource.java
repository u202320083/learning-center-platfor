package com.casoprofe.casoprofe.claims.interfaces.rest.resources;

import java.util.Date;

/**
 * Claim resource.
 * @summary
 * This resource represents a claim record in the REST API response.
 * Note: This resource does not include audit attributes (createdAt, updatedAt) as per requirements.
 * @since 1.0
 */
public record ClaimResource(
    Long claimId,
    String medicineId,
    String actionType,
    String legalType,
    String comments,
    Date registeredAt
) {
}

