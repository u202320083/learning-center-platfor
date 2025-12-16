package com.examen1.monitoring.domain.model.valueobjects;

/**
 * Task Priority Enumeration
 * <p>
 * Represents the priority level of a maintenance task.
 * </p>
 *
 * @author [Your Name]
 */
public enum TaskPriority {
    /**
     * Low priority task
     */
    LOW(0),
    
    /**
     * Medium priority task
     */
    MEDIUM(1),
    
    /**
     * High priority task
     */
    HIGH(2);

    private final int id;

    TaskPriority(int id) {
        this.id = id;
    }

    /**
     * Gets the numeric ID of the task priority
     *
     * @return the numeric ID
     */
    public int getId() {
        return id;
    }
}

