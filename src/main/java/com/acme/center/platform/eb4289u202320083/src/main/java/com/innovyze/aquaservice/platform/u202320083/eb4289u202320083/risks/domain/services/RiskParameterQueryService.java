package com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.risks.domain.services;

import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.risks.domain.model.aggregate.RiskParameter;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.risks.domain.model.queries.GetAllRiskParametersQuery;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.risks.domain.model.queries.GetRiskParameterByInfrastructureTypeAndFailureTypeQuery;

import java.util.List;
import java.util.Optional;

/**
 * RiskParameterQueryService
 * Service that handles risk parameter queries
 */
public interface RiskParameterQueryService {
    /**
     * Handle a get risk parameter by infrastructure type and failure type query
     * @param query The get risk parameter by infrastructure type and failure type query containing the infrastructure type and failure type
     * @return The risk parameter
     * @see GetRiskParameterByInfrastructureTypeAndFailureTypeQuery
     */
    Optional<RiskParameter> handle(GetRiskParameterByInfrastructureTypeAndFailureTypeQuery query);
    /**
     * Handle a get all risk parameters query
     * @param query The get all risk parameters query
     * @return The list of risk parameters
     * @see GetAllRiskParametersQuery
     */
    List<RiskParameter> handle(GetAllRiskParametersQuery query);
}
