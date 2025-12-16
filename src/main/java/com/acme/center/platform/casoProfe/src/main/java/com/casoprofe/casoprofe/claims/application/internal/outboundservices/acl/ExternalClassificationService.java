package com.casoprofe.casoprofe.claims.application.internal.outboundservices.acl;

import com.casoprofe.casoprofe.classifications.interfaces.acl.ClassificationsContextFacade;
import org.springframework.stereotype.Service;

/**
 * External Classification Service
 * @summary
 * This service allows the Claims bounded context to access classification validation
 * capabilities from the Classifications bounded context through the ACL.
 * @since 1.0
 */
@Service
public class ExternalClassificationService {
    private final ClassificationsContextFacade classificationsContextFacade;

    /**
     * Constructor
     *
     * @param classificationsContextFacade Classifications Context Facade
     */
    public ExternalClassificationService(ClassificationsContextFacade classificationsContextFacade) {
        this.classificationsContextFacade = classificationsContextFacade;
    }

    /**
     * Check if a classification exists with the given actionType and legalType
     * @param actionType The action type
     * @param legalType The legal type
     * @return true if a classification exists with the given combination, false otherwise
     */
    public boolean existsByActionTypeAndLegalType(String actionType, String legalType) {
        return classificationsContextFacade.existsByActionTypeAndLegalType(actionType, legalType);
    }
}

