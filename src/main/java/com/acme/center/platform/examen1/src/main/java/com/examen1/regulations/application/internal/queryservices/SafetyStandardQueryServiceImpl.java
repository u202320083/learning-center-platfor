package com.examen1.regulations.application.internal.queryservices;


import com.examen1.regulations.domain.model.aggregates.SafetyStandard;
import com.examen1.regulations.domain.model.queries.GetAllSafetyStandardsQuery;
import com.examen1.regulations.domain.model.queries.GetSafetyStandardByInfrastructureTypeAndParameterQuery;
import com.examen1.regulations.domain.services.SafetyStandardQueryService;
import com.examen1.regulations.infrastructure.persistence.jpa.repositories.SafetyStandardRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SafetyStandardQueryServiceImpl implements SafetyStandardQueryService {

    private final SafetyStandardRepository safetyStandardRepository;

    public SafetyStandardQueryServiceImpl(SafetyStandardRepository safetyStandardRepository) {
        this.safetyStandardRepository = safetyStandardRepository;
    }

    @Override
    public Optional<SafetyStandard> handle(GetSafetyStandardByInfrastructureTypeAndParameterQuery query){
        return safetyStandardRepository.findByInfrastructureTypeAndParameter(
                query.infrastructureType(),
                query.parameter()
        );
    }

    @Override
    public List<SafetyStandard> handle(GetAllSafetyStandardsQuery query ) {
        return safetyStandardRepository.findAll();
    }
    }

