package com.examen1.inspections.domain.model.queries;

/**
 * Query to get an inspection record by ID
 * <p>
 * This query is used to retrieve a specific inspection record by its ID.
 * </p>
 *
 * @param inspectionRecordId the inspection record ID. Cannot be null or less than 1
 * @author [Your Name]
 */
public record GetInspectionRecordByIdQuery(Long inspectionRecordId) {
    /**
     * Constructor with validation
     *
     * @param inspectionRecordId the inspection record ID
     * @throws IllegalArgumentException if inspectionRecordId is null or less than 1
     */
    public GetInspectionRecordByIdQuery {
        if (inspectionRecordId == null || inspectionRecordId < 1) {
            throw new IllegalArgumentException("inspectionRecordId cannot be null or less than 1");
        }
    }
}

