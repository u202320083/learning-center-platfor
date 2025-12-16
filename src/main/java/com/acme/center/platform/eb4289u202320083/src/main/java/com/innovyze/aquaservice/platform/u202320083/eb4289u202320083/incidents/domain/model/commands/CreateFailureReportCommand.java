package com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.domain.model.commands;

import java.time.LocalDateTime;

public record CreateFailureReportCommand(
        String assetCode,
        String infrastructureType,
        String failureType,
        Double reportedImpactValue,
        LocalDateTime reportedAt,
        LocalDateTime resolvedAt
) {
    public CreateFailureReportCommand {
        if(assetCode == null || assetCode.isBlank()) {
            throw new IllegalArgumentException("Asset code must not be null or blank");
        }
        if(infrastructureType == null || infrastructureType.isBlank()) {
            throw new IllegalArgumentException("Infrastructure type must not be null or blank");
        }
        if(failureType == null || failureType.isBlank()) {
            throw new IllegalArgumentException("Failure type must not be null or blank");
        }
        if(reportedImpactValue == null) {
            throw new IllegalArgumentException("Reported impact value must not be null");
        }
        if(reportedAt == null) {
            throw new IllegalArgumentException("Reported at must not be null");
        }
        if(resolvedAt != null && resolvedAt.isBefore(reportedAt)) {
            throw new IllegalArgumentException(
                    "resolvedAt cannot be before reportedAt date"
            );
        }
    }
}




