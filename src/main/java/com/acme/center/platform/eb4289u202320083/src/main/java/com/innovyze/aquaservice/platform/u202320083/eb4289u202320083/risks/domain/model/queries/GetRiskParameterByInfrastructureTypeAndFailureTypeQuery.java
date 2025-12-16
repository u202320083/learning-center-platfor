package com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.risks.domain.model.queries;

public record GetRiskParameterByInfrastructureTypeAndFailureTypeQuery(String infrastructureType, String failureType) {

    public GetRiskParameterByInfrastructureTypeAndFailureTypeQuery {
        if (infrastructureType == null || infrastructureType.isBlank()) {
            throw new IllegalArgumentException("infrastructureType cannot be null or empty");
        }
        if (failureType == null || failureType.isBlank()) {
            throw new IllegalArgumentException("failureType cannot be null or empty");
        }
    }

}
