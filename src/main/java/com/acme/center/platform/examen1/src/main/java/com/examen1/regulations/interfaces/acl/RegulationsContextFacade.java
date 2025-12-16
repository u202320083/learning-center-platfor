package com.examen1.regulations.interfaces.acl;


/**
 * Regulations Context Facade
 * <p>
 * Anti-Corruption Layer facade that exposes safety standard capabilities to other bounded contexts.
 * This facade provides a clean interface for other contexts to query safety standards without
 * directly depending on the regulations domain model.
 * </p>
 *
 * @author [Your Name]
 */

public interface RegulationsContextFacade {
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
    Double[] fetchSafetyStandardValues(String infrastructureType, String parameter);
}

