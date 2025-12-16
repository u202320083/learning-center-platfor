package com.casoprofe.casoprofe.claims.domain.model.events;

import com.casoprofe.casoprofe.shared.domain.model.valueobjects.MedicineId;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

/**
 * ReviewRecordRegisteredEvent
 * Event that represents the registration of a claim record that requires a review
 * @summary
 * This event is emitted when a claim is registered with specific actionType and legalType values
 * that require a review to be created in the Reviews bounded context.
 * @see ApplicationEvent
 * @see MedicineId
 * @since 1.0
 */
@Getter
public class ReviewRecordRegisteredEvent extends ApplicationEvent {
    private final MedicineId medicineId;
    private final String legalType;
    
    /**
     * ReviewRecordRegisteredEvent Constructor
     * @param source The source of the event (the Claim aggregate)
     * @param medicineId The medicine identifier
     * @param legalType The legal type that determines the review type
     * @see ApplicationEvent
     * @see MedicineId
     */
    public ReviewRecordRegisteredEvent(Object source, MedicineId medicineId, String legalType) {
        super(source);
        this.medicineId = medicineId;
        this.legalType = legalType;
    }
}

