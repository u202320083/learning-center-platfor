package com.casoprofe.casoprofe.reviews.domain.services;

import com.casoprofe.casoprofe.reviews.domain.model.aggregates.Review;
import com.casoprofe.casoprofe.reviews.domain.model.queries.GetAllReviewsQuery;

import java.util.List;

/**
 * ReviewQueryService
 * Service that handles review queries
 * @summary
 * This service interface defines the contract for handling review-related queries.
 * It follows the CQRS pattern by separating query operations from command operations.
 * @since 1.0
 */
public interface ReviewQueryService {
    /**
     * Handle a get all reviews query
     * @param query The get all reviews query
     * @return The list of reviews
     * @see GetAllReviewsQuery
     */
    List<Review> handle(GetAllReviewsQuery query);
}

