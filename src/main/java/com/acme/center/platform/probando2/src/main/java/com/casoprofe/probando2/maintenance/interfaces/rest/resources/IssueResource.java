package com.casoprofe.probando2.maintenance.interfaces.rest.resources;

import com.casoprofe.probando2.maintenance.domain.model.valueobjects.IssueType;

import java.util.Date;

/**
 * Issue Resource
 * <p>
 * Resource representing an issue in REST API responses.
 * This resource excludes audit fields (createdAt, updatedAt) as per requirements.
 * </p>
 *
 * @param id the issue ID
 * @param firstStudentBusVin the bus VIN as a string (UUID)
 * @param issueType the type of issue
 * @param registeredAt the date when the issue was registered
 * @author Carlos Flores
 */
public record IssueResource(
        Long id,
        String firstStudentBusVin,
        IssueType issueType,
        Date registeredAt
) {
}

