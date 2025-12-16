package com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.risks.application.internal.queryservices;

import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.risks.domain.model.aggregate.RiskParameter;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.risks.domain.model.queries.GetAllRiskParametersQuery;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.risks.domain.model.queries.GetRiskParameterByInfrastructureTypeAndFailureTypeQuery;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.risks.domain.services.RiskParameterQueryService;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.risks.infrastructure.persistence.jpa.repositories.RiskParameterRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Implementation of the RiskParameterQueryService interface.
 */
@Service
public class RiskParameterQueryServiceImpl implements RiskParameterQueryService {
    private final RiskParameterRepository riskParameterRepository;

    /**
     * Constructor.
     *
     * @param riskParameterRepository the risk parameter repository
     * @see RiskParameterRepository
     */
    public RiskParameterQueryServiceImpl(RiskParameterRepository riskParameterRepository) {
        this.riskParameterRepository = riskParameterRepository;
    }

    // inherited javadoc
    @Override
    public Optional<RiskParameter> handle(GetRiskParameterByInfrastructureTypeAndFailureTypeQuery query) {
        return riskParameterRepository.findByInfrastructureTypeAndFailureType(
                query.infrastructureType(),
                query.failureType()
        );
    }

    // inherited javadoc
    @Override
    public List<RiskParameter> handle(GetAllRiskParametersQuery query) {
        return riskParameterRepository.findAll();
    }
}

