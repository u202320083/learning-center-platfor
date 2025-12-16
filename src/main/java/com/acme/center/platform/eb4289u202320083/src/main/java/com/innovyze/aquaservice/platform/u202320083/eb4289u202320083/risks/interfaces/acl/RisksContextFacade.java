package com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.risks.interfaces.acl;

import java.util.Optional;

/**
 * RisksContextFacade
 */
public interface RisksContextFacade {

    /**
     * Fetches risk parameter values for a given infrastructure type and failure type.
     * <p>
     * The returned array contains three values in the following order:
     * <ul>
     *   <li>Index 0: minImpactValue - Minimum expected impact value</li>
     *   <li>Index 1: maxImpactValue - Maximum expected impact value</li>
     *   <li>Index 2: severityThreshold - Threshold above which the impact is considered severe</li>
     * </ul>
     * </p>
     *
     * @param infrastructureType The type of infrastructure (e.g., "WATER_PIPE", "SEWER_LINE")
     * @param failureType The type of failure (e.g., "burst", "overflow")
     * @return An Optional containing an array with [minImpactValue, maxImpactValue, severityThreshold]
     *         if the parameter exists, or empty if not found
     */
    Optional<Double[]> fetchRiskParameterValues(String infrastructureType, String failureType);
}

