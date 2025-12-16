package com.casoprofe.casoprofe.reviews.application.internal.queryservices;

import com.casoprofe.casoprofe.reviews.domain.model.aggregates.Review;
import com.casoprofe.casoprofe.reviews.domain.model.queries.GetAllReviewsQuery;
import com.casoprofe.casoprofe.reviews.domain.services.ReviewQueryService;
import com.casoprofe.casoprofe.reviews.infrastructure.persistence.jpa.repositories.ReviewRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implementation of the ReviewQueryService interface.
 * @since 1.0
 */
@Service
public class ReviewQueryServiceImpl implements ReviewQueryService {
    private final ReviewRepository reviewRepository;

    /**
     * Constructor.
     *
     * @param reviewRepository the review repository
     * @see ReviewRepository
     */
    public ReviewQueryServiceImpl(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;
    }

    // inherited javadoc
    @Override
    public List<Review> handle(GetAllReviewsQuery query) {
        return reviewRepository.findAll();
    }
}

