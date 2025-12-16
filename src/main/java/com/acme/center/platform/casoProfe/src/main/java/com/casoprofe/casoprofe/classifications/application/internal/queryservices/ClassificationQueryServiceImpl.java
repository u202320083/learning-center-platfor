package com.casoprofe.casoprofe.classifications.application.internal.queryservices;

import com.casoprofe.casoprofe.classifications.domain.model.aggregates.Classification;
import com.casoprofe.casoprofe.classifications.domain.model.queries.ExistsClassificationByActionTypeAndLegalTypeQuery;
import com.casoprofe.casoprofe.classifications.domain.model.queries.GetAllClassificationsQuery;
import com.casoprofe.casoprofe.classifications.domain.services.ClassificationQueryService;
import com.casoprofe.casoprofe.classifications.infrastructure.persistence.jpa.repositories.ClassificationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implementation of the ClassificationQueryService interface.
 * @summary
 * This class is responsible for handling classification-related queries.
 * @see ClassificationQueryService
 * @see ClassificationRepository
 * @since 1.0
 */
@Service
public class ClassificationQueryServiceImpl implements ClassificationQueryService {
    private final ClassificationRepository classificationRepository;

    /**
     * Constructor.
     *
     * @param classificationRepository the classification repository
     * @see ClassificationRepository
     */
    public ClassificationQueryServiceImpl(ClassificationRepository classificationRepository) {
        this.classificationRepository = classificationRepository;
    }

    // inherited javadoc
    @Override
    public List<Classification> handle(GetAllClassificationsQuery query) {
        return classificationRepository.findAll();
    }

    // inherited javadoc
    @Override
    public boolean handle(ExistsClassificationByActionTypeAndLegalTypeQuery query) {
        return classificationRepository.existsByActionTypeAndLegalType(query.actionType(), query.legalType());
    }
}

