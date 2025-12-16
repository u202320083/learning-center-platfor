package com.examen1.regulations.application.acl;

import com.examen1.regulations.domain.model.queries.GetSafetyStandardByInfrastructureTypeAndParameterQuery;
import com.examen1.regulations.domain.services.SafetyStandardQueryService;
import com.examen1.regulations.interfaces.acl.RegulationsContextFacade;
import org.springframework.stereotype.Service;

/**
 * Implementation of RegulationsContextFacade
 * <p>
 * This class implements the Anti-Corruption Layer facade that exposes safety standard
 * capabilities to other bounded contexts. It uses the SafetyStandardQueryService to
 * fetch safety standards from the regulations domain.
 * </p>
 *
 * @author [Your Name]
 */
@Service
public class RegulationsContextFacadeImpl implements RegulationsContextFacade {
    private final SafetyStandardQueryService safetyStandardQueryService;

    /**
     * Constructor
     *
     * @param safetyStandardQueryService the query service to fetch safety standards
     */
    public RegulationsContextFacadeImpl(SafetyStandardQueryService safetyStandardQueryService) {
        this.safetyStandardQueryService = safetyStandardQueryService;
    }

    /**
     * Fetches safety standard values by infrastructure type and parameter
     * <p>
     * Returns the minimum and maximum acceptable values for a specific parameter
     * of a given infrastructure type. This is used by inspections context to validate
     * measured values against safety standards.
     * </p>
     *
     * @param infrastructureType the type of infrastructure (e.g., TRACK, SWITCH, BRIDGE)
     * @param parameter the parameter name (e.g., rail_alignment, gauge_width)
     * @return an array with [minAcceptableValue, maxAcceptableValue] if found, null otherwise
     */
    @Override
    public Double[] fetchSafetyStandardValues(String infrastructureType, String parameter) {
        var query = new GetSafetyStandardByInfrastructureTypeAndParameterQuery(infrastructureType, parameter);
        var safetyStandard = safetyStandardQueryService.handle(query);
        
        if (safetyStandard.isEmpty()) {
            return null;
        }
        
        var standard = safetyStandard.get();
        return new Double[]{
            standard.getMinAcceptableValue(),
            standard.getMaxAcceptableValue()
        };
    }
}

