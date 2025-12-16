package com.examen1.regulations.domain.services;

import com.examen1.regulations.domain.model.aggregates.SafetyStandard;
import com.examen1.regulations.domain.model.queries.GetAllSafetyStandardsQuery;
import com.examen1.regulations.domain.model.queries.GetSafetyStandardByInfrastructureTypeAndParameterQuery;

import java.util.List;
import java.util.Optional;

public interface SafetyStandardQueryService {
    Optional<SafetyStandard> handle (GetSafetyStandardByInfrastructureTypeAndParameterQuery query);

    List<SafetyStandard> handle (GetAllSafetyStandardsQuery query);
}
