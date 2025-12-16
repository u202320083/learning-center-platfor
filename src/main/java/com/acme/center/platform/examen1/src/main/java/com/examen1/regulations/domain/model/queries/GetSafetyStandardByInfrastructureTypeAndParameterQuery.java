package com.examen1.regulations.domain.model.queries;

public record GetSafetyStandardByInfrastructureTypeAndParameterQuery(String infrastructureType, String parameter) {

    public GetSafetyStandardByInfrastructureTypeAndParameterQuery {
        if (infrastructureType == null || infrastructureType.isBlank()) {
            throw new IllegalArgumentException("infrastructureType cannot be null or empty");
        }
        if (parameter == null || parameter.isBlank()) {
            throw new IllegalArgumentException("parameter cannot be null or empty");
        }
    }

}
