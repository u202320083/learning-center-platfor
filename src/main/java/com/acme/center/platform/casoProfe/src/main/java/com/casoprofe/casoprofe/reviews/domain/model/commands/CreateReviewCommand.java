package com.casoprofe.casoprofe.reviews.domain.model.commands;

import com.casoprofe.casoprofe.reviews.domain.model.valueobjects.ReviewType;
import com.casoprofe.casoprofe.shared.domain.model.valueobjects.MedicineId;

/**
 * Command to create a review record
 * @param medicineId The medicine identifier. Cannot be null.
 * @param reviewType The review type. Cannot be null.
 * @summary
 * This command is used to create a new review record.
 * The publishedAt date will be generated automatically at the moment of registration.
 * @since 1.0
 */
public record CreateReviewCommand(
    MedicineId medicineId,
    ReviewType reviewType
) {
    /**
     * Constructor with validation
     * @param medicineId The medicine identifier
     * @param reviewType The review type
     * @throws IllegalArgumentException if any parameter is invalid
     */
    public CreateReviewCommand {
        if (medicineId == null) {
            throw new IllegalArgumentException("medicineId cannot be null");
        }
        if (reviewType == null) {
            throw new IllegalArgumentException("reviewType cannot be null");
        }
    }
}

