package com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.interfaces.rest.resources;

import java.time.LocalDateTime;

/**
 * Failure report resource.
 */
public record FailureReportResource(
        Long id,
        String assetCode,
        String infrastructureType,
        String failureType,
        Double reportedImpactValue,
        String state,
        LocalDateTime reportedAt,
        LocalDateTime resolvedAt
) {
}

