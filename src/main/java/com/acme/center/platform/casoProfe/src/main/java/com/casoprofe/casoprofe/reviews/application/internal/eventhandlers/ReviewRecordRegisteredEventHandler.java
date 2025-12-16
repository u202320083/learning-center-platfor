package com.casoprofe.casoprofe.reviews.application.internal.eventhandlers;

import com.casoprofe.casoprofe.claims.domain.model.events.ReviewRecordRegisteredEvent;
import com.casoprofe.casoprofe.reviews.domain.model.commands.CreateReviewCommand;
import com.casoprofe.casoprofe.reviews.domain.model.valueobjects.ReviewType;
import com.casoprofe.casoprofe.reviews.domain.services.ReviewCommandService;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

/**
 * Event handler for the ReviewRecordRegisteredEvent.
 * @summary
 * This event handler processes the ReviewRecordRegisteredEvent emitted by the Claims bounded context
 * and creates a review record in the Reviews bounded context.
 * The reviewType is determined based on the legalType:
 * - "Prescription medications" → URGENT
 * - "Specially controlled medications" → REGULATORY
 * @since 1.0
 */
@Service
public class ReviewRecordRegisteredEventHandler {
    private final ReviewCommandService reviewCommandService;

    /**
     * Constructor.
     *
     * @param reviewCommandService the review command service
     * @see ReviewCommandService
     */
    public ReviewRecordRegisteredEventHandler(ReviewCommandService reviewCommandService) {
        this.reviewCommandService = reviewCommandService;
    }

    /**
     * Handles the ReviewRecordRegisteredEvent.
     * <p>
     *     Creates a review record when a claim requires a review. The review type is determined by the legalType:
     *     - "Prescription medications" → URGENT
     *     - "Specially controlled medications" → REGULATORY
     * </p>
     *
     * @param event The {@link ReviewRecordRegisteredEvent} event
     */
    @EventListener
    public void on(ReviewRecordRegisteredEvent event) {
        var reviewType = determineReviewType(event.getLegalType());
        var createReviewCommand = new CreateReviewCommand(event.getMedicineId(), reviewType);
        reviewCommandService.handle(createReviewCommand);
    }

    /**
     * Determines the review type based on the legal type.
     * @param legalType The legal type from the event
     * @return The review type (URGENT for "Prescription medications", REGULATORY for "Specially controlled medications")
     */
    private ReviewType determineReviewType(String legalType) {
        if ("Prescription medications".equals(legalType)) {
            return ReviewType.URGENT;
        } else {
            return ReviewType.REGULATORY;
        }
    }
}

