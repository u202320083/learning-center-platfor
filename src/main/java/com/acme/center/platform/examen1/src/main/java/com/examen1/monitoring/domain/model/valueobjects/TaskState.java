package com.examen1.monitoring.domain.model.valueobjects;

/**
 * Task State Enumeration
 * <p>
 * Represents the possible states of a maintenance task.
 * </p>
 *
 * @author [Your Name]
 */
public enum TaskState {
    /**
     * Task is open and ready to be worked on
     */
    OPEN(0),
    
    /**
     * Task is currently in progress
     */
    IN_PROGRESS(1),
    
    /**
     * Task has been completed
     */
    COMPLETED(2),
    
    /**
     * Task has been cancelled
     */
    CANCELLED(3);

    private final int id;

    TaskState(int id) {
        this.id = id;
    }

    /**
     * Gets the numeric ID of the task state
     *
     * @return the numeric ID
     */
    public int getId() {
        return id;
    }
}

