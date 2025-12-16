package com.casoprofe.casoprofe.reviews.domain.model.aggregates;

import com.casoprofe.casoprofe.reviews.domain.model.commands.CreateReviewCommand;
import com.casoprofe.casoprofe.reviews.domain.model.valueobjects.ReviewType;
import com.casoprofe.casoprofe.shared.domain.model.aggregates.AuditableAbstractAggregateRoot;
import com.casoprofe.casoprofe.shared.domain.model.valueobjects.MedicineId;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
import lombok.Getter;

import java.util.Date;

/**
 * Review aggregate root
 * @summary
 * This aggregate root represents a review record.
 * A review contains medicineId, reviewType, and publishedAt information.
 * @see MedicineId
 * @see ReviewType
 * @since 1.0
 */
@Getter
@Entity
public class Review extends AuditableAbstractAggregateRoot<Review> {
    @Embedded
    @Column(name = "medicine_id")
    private MedicineId medicineId;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ReviewType reviewType;
    
    @Column(nullable = false)
    private Date publishedAt;

    /**
     * Default constructor
     */
    public Review() {
        this.publishedAt = new Date();
    }

    /**
     * Create a new review with the given information
     * @param medicineId The medicine identifier. Cannot be null.
     * @param reviewType The review type. Cannot be null.
     * @param publishedAt The publication date. Cannot be null. Generated automatically if not provided.
     * @throws IllegalArgumentException if any parameter is invalid
     */
    public Review(MedicineId medicineId, ReviewType reviewType, Date publishedAt) {
        if (medicineId == null) {
            throw new IllegalArgumentException("medicineId cannot be null");
        }
        if (reviewType == null) {
            throw new IllegalArgumentException("reviewType cannot be null");
        }
        if (publishedAt == null) {
            throw new IllegalArgumentException("publishedAt cannot be null");
        }
        
        this.medicineId = medicineId;
        this.reviewType = reviewType;
        this.publishedAt = publishedAt;
    }

    /**
     * Create a new review with information from the command
     * @param command The command to create the review
     * @see CreateReviewCommand
     */
    public Review(CreateReviewCommand command) {
        if (command.medicineId() == null) {
            throw new IllegalArgumentException("medicineId cannot be null");
        }
        if (command.reviewType() == null) {
            throw new IllegalArgumentException("reviewType cannot be null");
        }
        
        this.medicineId = command.medicineId();
        this.reviewType = command.reviewType();
        // publishedAt is generated automatically at the moment of registration
        this.publishedAt = new Date();
    }
}

