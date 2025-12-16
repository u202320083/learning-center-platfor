package com.examen1.inspections.application.internal.outboundservices.acl;

import com.examen1.regulations.interfaces.acl.RegulationsContextFacade;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * External Regulations Service
 * <p>
 * Anti-Corruption Layer service that consumes capabilities from the regulations bounded context.
 * This service provides a clean interface for the inspections context to query safety standards
 * without directly depending on the regulations domain model.
 * </p>
 *
 * @author [Your Name]
 */
@Service
public class ExternalRegulationsService {
    private final RegulationsContextFacade regulationsContextFacade;

    /**
     * Constructor
     *
     * @param regulationsContextFacade the regulations context facade
     */
    public ExternalRegulationsService(RegulationsContextFacade regulationsContextFacade) {
        this.regulationsContextFacade = regulationsContextFacade;
    }

    /**
     * Fetches safety standard values by infrastructure type and parameter
     *
     * @param infrastructureType the type of infrastructure (e.g., TRACK, SWITCH, BRIDGE)
     * @param parameter the parameter name (e.g., rail_alignment, gauge_width)
     * @return an Optional containing an array with [minAcceptableValue, maxAcceptableValue] if found
     */
    public Optional<Double[]> fetchSafetyStandardValues(String infrastructureType, String parameter) {
        var values = regulationsContextFacade.fetchSafetyStandardValues(infrastructureType, parameter);
        return values == null ? Optional.empty() : Optional.of(values);
    }
}

