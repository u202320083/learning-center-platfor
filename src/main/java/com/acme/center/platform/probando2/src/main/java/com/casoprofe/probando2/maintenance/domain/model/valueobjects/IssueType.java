package com.casoprofe.probando2.maintenance.domain.model.valueobjects;

/**
 * IssueType Enumeration
 * <p>
 * Represents the possible types of issues that can be reported for a bus.
 * </p>
 *
 * @author Carlos Flores
 */
public enum IssueType {
    /**
     * Issue related to fuel efficiency being out of threshold range
     */
    FUEL_EFFICIENCY(0),

    /**
     * Issue related to wheel alignment problems
     */
    WHEEL_ALIGNMENT(1),

    /**
     * Issue related to electrical system failures
     */
    ELECTRIC_FAILURE(2),

    /**
     * Other types of issues
     */
    OTHER(3);

    private final int id;

    IssueType(int id) {
        this.id = id;
    }

    /**
     * Gets the numeric ID of the issue type
     *
     * @return the numeric ID
     */
    public int getId() {
        return id;
    }
}

