package com.casoprofe.casoprofe.classifications.application.acl;

import com.casoprofe.casoprofe.classifications.domain.model.queries.ExistsClassificationByActionTypeAndLegalTypeQuery;
import com.casoprofe.casoprofe.classifications.domain.services.ClassificationQueryService;
import com.casoprofe.casoprofe.classifications.interfaces.acl.ClassificationsContextFacade;
import org.springframework.stereotype.Service;

/**
 * ClassificationsContextFacadeImpl
 * @summary
 * Implementation of the ClassificationsContextFacade that exposes classification validation
 * capabilities to other bounded contexts.
 * @since 1.0
 */
@Service
public class ClassificationsContextFacadeImpl implements ClassificationsContextFacade {
    private final ClassificationQueryService classificationQueryService;

    public ClassificationsContextFacadeImpl(ClassificationQueryService classificationQueryService) {
        this.classificationQueryService = classificationQueryService;
    }

    @Override
    public boolean existsByActionTypeAndLegalType(String actionType, String legalType) {
        var query = new ExistsClassificationByActionTypeAndLegalTypeQuery(actionType, legalType);
        return classificationQueryService.handle(query);
    }
}

