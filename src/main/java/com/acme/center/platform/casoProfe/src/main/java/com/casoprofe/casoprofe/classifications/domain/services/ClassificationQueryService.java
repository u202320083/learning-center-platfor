package com.casoprofe.casoprofe.classifications.domain.services;

import com.casoprofe.casoprofe.classifications.domain.model.aggregates.Classification;
import com.casoprofe.casoprofe.classifications.domain.model.queries.ExistsClassificationByActionTypeAndLegalTypeQuery;
import com.casoprofe.casoprofe.classifications.domain.model.queries.GetAllClassificationsQuery;

import java.util.List;

/**
 * ClassificationQueryService
 * Service that handles classification queries
 * @summary
 * This service interface defines the contract for handling classification-related queries.
 * It follows the CQRS pattern by separating query operations from command operations.
 * @since 1.0
 */
public interface ClassificationQueryService {
    /**
     * Handle a get all classifications query
     * @param query The get all classifications query
     * @return The list of classifications
     * @see GetAllClassificationsQuery
     */
    List<Classification> handle(GetAllClassificationsQuery query);
    
    /**
     * Handle a check if classification exists query
     * @param query The query containing actionType and legalType
     * @return true if a classification exists with the given combination, false otherwise
     * @see ExistsClassificationByActionTypeAndLegalTypeQuery
     */
    boolean handle(ExistsClassificationByActionTypeAndLegalTypeQuery query);
}

