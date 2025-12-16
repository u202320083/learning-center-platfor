package com.casoprofe.casoprofe.claims.domain.model.aggregates;

import com.casoprofe.casoprofe.claims.domain.model.events.ReviewRecordRegisteredEvent;
import com.casoprofe.casoprofe.shared.domain.model.aggregates.AuditableAbstractAggregateRoot;
import com.casoprofe.casoprofe.shared.domain.model.valueobjects.MedicineId;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import lombok.Getter;
import org.apache.logging.log4j.util.Strings;

import java.util.Date;

/**
 * Claim aggregate root
 * @summary
 * This aggregate root represents a claim record.
 * A claim contains medicineId, actionType, legalType, comments, and registeredAt information.
 * @see MedicineId
 * @see ReviewRecordRegisteredEvent
 * @since 1.0
 */
@Getter
@Entity
public class Claim extends AuditableAbstractAggregateRoot<Claim> {
    @Embedded
    @Column(name = "medicine_id")
    private MedicineId medicineId;
    
    private String actionType;
    private String legalType;
    private String comments;
    private Date registeredAt;

    /**
     * Default constructor
     */
    public Claim() {
        this.actionType = Strings.EMPTY;
        this.legalType = Strings.EMPTY;
        this.comments = Strings.EMPTY;
        this.registeredAt = new Date();
    }

    /**
     * Create a new claim with the given information
     * @param medicineId The medicine identifier. Cannot be null.
     * @param actionType The action type. Cannot be null or blank.
     * @param legalType The legal type. Cannot be null or blank.
     * @param comments The comments. Cannot be null or blank.
     * @param registeredAt The registration date. Cannot be null and must not be greater than current date.
     * @throws IllegalArgumentException if any parameter is invalid
     */
    public Claim(MedicineId medicineId, String actionType, String legalType, String comments, Date registeredAt) {
        if (medicineId == null) {
            throw new IllegalArgumentException("medicineId cannot be null");
        }
        if (actionType == null || actionType.isBlank()) {
            throw new IllegalArgumentException("actionType cannot be null or blank");
        }
        if (legalType == null || legalType.isBlank()) {
            throw new IllegalArgumentException("legalType cannot be null or blank");
        }
        if (comments == null || comments.isBlank()) {
            throw new IllegalArgumentException("comments cannot be null or blank");
        }
        if (registeredAt == null) {
            throw new IllegalArgumentException("registeredAt cannot be null");
        }
        
        // Business rule: registeredAt must not be greater than current date
        Date currentDate = new Date();
        if (registeredAt.after(currentDate)) {
            throw new IllegalArgumentException("registeredAt cannot be greater than current date");
        }
        
        this.medicineId = medicineId;
        this.actionType = actionType;
        this.legalType = legalType;
        this.comments = comments;
        this.registeredAt = registeredAt;
        
        // Business rule: Emit ReviewRecordRegisteredEvent if conditions are met
        if (shouldEmitReviewEvent()) {
            this.addDomainEvent(new ReviewRecordRegisteredEvent(this, medicineId, legalType));
        }
    }

    /**
     * Determines if a ReviewRecordRegisteredEvent should be emitted
     * @return true if actionType is "Antibiotics" or "Analgesics" 
     *         and legalType is "Prescription medications" or "Specially controlled medications"
     */
    private boolean shouldEmitReviewEvent() {
        boolean isActionTypeValid = "Antibiotics".equals(actionType) || "Analgesics".equals(actionType);
        boolean isLegalTypeValid = "Prescription medications".equals(legalType) 
                || "Specially controlled medications".equals(legalType);
        return isActionTypeValid && isLegalTypeValid;
    }
}

