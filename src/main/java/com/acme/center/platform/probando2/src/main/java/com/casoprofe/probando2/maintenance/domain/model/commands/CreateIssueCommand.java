package com.casoprofe.probando2.maintenance.domain.model.commands;

import com.casoprofe.probando2.maintenance.domain.model.valueobjects.IssueType;

/**
 * Command to create an issue
 * <p>
 * This command is used to create a new issue for a bus.
 * </p>
 *
 * @param firstStudentBusVin the bus VIN (UUID string). Cannot be null or blank
 * @param issueType the type of issue. Cannot be null
 * @author Carlos Flores
 */
public record CreateIssueCommand(
        String firstStudentBusVin,
        IssueType issueType
) {
    /**
     * Constructor with validation
     *
     * @throws IllegalArgumentException if firstStudentBusVin is null or blank
     * @throws IllegalArgumentException if issueType is null
     */
    public CreateIssueCommand {
        if (firstStudentBusVin == null || firstStudentBusVin.isBlank()) {
            throw new IllegalArgumentException("firstStudentBusVin cannot be null or blank");
        }
        if (issueType == null) {
            throw new IllegalArgumentException("issueType cannot be null");
        }
    }
}

