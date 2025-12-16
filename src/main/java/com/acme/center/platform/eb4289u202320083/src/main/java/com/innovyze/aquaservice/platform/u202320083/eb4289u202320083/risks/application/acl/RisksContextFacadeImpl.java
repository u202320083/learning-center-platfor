package com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.risks.application.acl;

import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.risks.domain.model.queries.GetRiskParameterByInfrastructureTypeAndFailureTypeQuery;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.risks.domain.services.RiskParameterQueryService;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.risks.interfaces.acl.RisksContextFacade;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class RisksContextFacadeImpl implements RisksContextFacade {
    private final RiskParameterQueryService riskParameterQueryService;

    public RisksContextFacadeImpl(RiskParameterQueryService riskParameterQueryService) {
        this.riskParameterQueryService = riskParameterQueryService;
    }

    @Override
    public Optional<Double[]> fetchRiskParameterValues(String infrastructureType, String failureType) {
        var query = new GetRiskParameterByInfrastructureTypeAndFailureTypeQuery(infrastructureType, failureType);
        var riskParameter = riskParameterQueryService.handle(query);
        
        if (riskParameter.isEmpty()) {
            return Optional.empty();
        }
        
        var parameter = riskParameter.get();
        return Optional.of(new Double[]{
                parameter.getMinImpactValue(),
                parameter.getMaxImpactValue(),
                parameter.getSeverityThreshold()
        });
    }
}

