package com.casoprofe.casoprofe.reviews.application.internal.commandservices;

import com.casoprofe.casoprofe.reviews.domain.model.commands.CreateReviewCommand;
import com.casoprofe.casoprofe.reviews.domain.model.aggregates.Review;
import com.casoprofe.casoprofe.reviews.domain.services.ReviewCommandService;
import com.casoprofe.casoprofe.reviews.infrastructure.persistence.jpa.repositories.ReviewRepository;
import org.springframework.stereotype.Service;

/**
 * Implementation of the ReviewCommandService interface.
 * <p>This class is responsible for handling the commands related to the Review aggregate. It requires a ReviewRepository.</p>
 * @see ReviewCommandService
 * @see ReviewRepository
 * @since 1.0
 */
@Service
public class ReviewCommandServiceImpl implements ReviewCommandService {
    private final ReviewRepository reviewRepository;

    /**
     * Constructor of the class.
     * @param reviewRepository the repository to be used by the class.
     */
    public ReviewCommandServiceImpl(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;
    }

    // inherit javadoc
    @Override
    public Long handle(CreateReviewCommand command) {
        var review = new Review(command);
        try {
            reviewRepository.save(review);
        } catch (Exception e) {
            throw new IllegalArgumentException("Error saving review: %s".formatted(e.getMessage()));
        }
        return review.getId();
    }
}

