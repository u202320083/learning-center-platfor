package com.casoprofe.casoprofe.classifications.interfaces.acl;

/**
 * ClassificationsContextFacade
 * @summary
 * This facade exposes capabilities from the Classifications bounded context
 * to other bounded contexts that need to validate classification data.
 * @since 1.0
 */
public interface ClassificationsContextFacade {
    /**
     * Check if a classification exists with the given actionType and legalType
     * @param actionType The action type
     * @param legalType The legal type
     * @return true if a classification exists with the given combination, false otherwise
     */
    boolean existsByActionTypeAndLegalType(String actionType, String legalType);
}

