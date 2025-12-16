package com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.interfaces.rest.resources;

import java.time.LocalDateTime;

/**
 * Create failure report resource.
 */
public record CreateFailureReportResource(
        String assetCode,
        String infrastructureType,
        String failureType,
        Double reportedImpactValue,
        LocalDateTime reportedAt,
        LocalDateTime resolvedAt
) {
    /**
     * Validates the resource.
     * @throws IllegalArgumentException if any required field is null or blank.
     */
    public CreateFailureReportResource {
        if (assetCode == null || assetCode.isBlank()) {
            throw new IllegalArgumentException("Asset code is required");
        }
        if (infrastructureType == null || infrastructureType.isBlank()) {
            throw new IllegalArgumentException("Infrastructure type is required");
        }
        if (failureType == null || failureType.isBlank()) {
            throw new IllegalArgumentException("Failure type is required");
        }
        if (reportedImpactValue == null) {
            throw new IllegalArgumentException("Reported impact value is required");
        }
        if (reportedAt == null) {
            throw new IllegalArgumentException("Reported at is required");
        }
    }
}

