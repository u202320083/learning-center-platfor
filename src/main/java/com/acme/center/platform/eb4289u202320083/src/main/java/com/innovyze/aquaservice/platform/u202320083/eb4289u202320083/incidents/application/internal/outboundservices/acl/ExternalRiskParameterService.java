package com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.application.internal.outboundservices.acl;

import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.risks.interfaces.acl.RisksContextFacade;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * External Risk Parameter Service
 */
@Service
public class ExternalRiskParameterService {
    private final RisksContextFacade risksContextFacade;

    /**
     * Constructor
     *
     * @param risksContextFacade Risks Context Facade
     */
    public ExternalRiskParameterService(RisksContextFacade risksContextFacade) {
        this.risksContextFacade = risksContextFacade;
    }

    /**
     * Fetch Risk Parameter Values
     * @param infrastructureType the infrastructure type
     * @param failureType the failure type
     * @return An {@link Optional} of {@link Double[]} containing [minImpactValue, maxImpactValue, severityThreshold]
     */
    public Optional<Double[]> fetchRiskParameterValues(String infrastructureType, String failureType) {
        return risksContextFacade.fetchRiskParameterValues(infrastructureType, failureType);
    }
}

