package com.casoprofe.casoprofe.reviews.domain.services;

import com.casoprofe.casoprofe.reviews.domain.model.commands.CreateReviewCommand;

/**
 * ReviewCommandService
 * Service that handles review commands
 * @summary
 * This service interface defines the contract for handling review-related commands.
 * It follows the CQRS pattern by separating command operations from query operations.
 * @since 1.0
 */
public interface ReviewCommandService {
    /**
     * Handle a create review command
     * @param command The create review command containing the review data
     * @return The ID of the created review
     * @see CreateReviewCommand
     */
    Long handle(CreateReviewCommand command);
}

