package com.examen1.inspections.domain.model.valueobjects;

/**
 * Inspection State Enumeration
 * <p>
 * Represents the possible states of an inspection record.
 * </p>
 *
 * @author [Your Name]
 */
public enum InspectionState {
    /**
     * Inspection value is within acceptable range
     */
    ACCEPTED(0),
    
    /**
     * Inspection value is outside acceptable range and requires attention
     */
    FLAGGED(1),
    
    /**
     * Inspection value is critically outside acceptable range
     */
    REJECTED(2);

    private final int id;

    InspectionState(int id) {
        this.id = id;
    }

    /**
     * Gets the numeric ID of the inspection state
     *
     * @return the numeric ID
     */
    public int getId() {
        return id;
    }
}

