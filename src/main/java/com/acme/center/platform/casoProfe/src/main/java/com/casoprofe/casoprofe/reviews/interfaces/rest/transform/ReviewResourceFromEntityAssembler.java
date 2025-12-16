package com.casoprofe.casoprofe.reviews.interfaces.rest.transform;

import com.casoprofe.casoprofe.reviews.domain.model.aggregates.Review;
import com.casoprofe.casoprofe.reviews.interfaces.rest.resources.ReviewResource;

/**
 * Assembler to convert a Review entity to a ReviewResource.
 * @since 1.0
 */
public class ReviewResourceFromEntityAssembler {
    /**
     * Converts a Review entity to a ReviewResource.
     *
     * @param entity The {@link Review} entity to convert.
     * @return The {@link ReviewResource} resource that results from the conversion.
     */
    public static ReviewResource toResourceFromEntity(Review entity) {
        return new ReviewResource(
            entity.getId(),
            entity.getMedicineId().medicineId(),
            entity.getReviewType(),
            entity.getPublishedAt()
        );
    }
}

