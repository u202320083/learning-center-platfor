package com.examen1.inspections.domain.services;


import com.examen1.inspections.domain.model.aggregate.InspectionRecord;
import com.examen1.inspections.domain.model.queries.ExistsInspectionRecordByVehicleCodeAndDateQuery;
import com.examen1.inspections.domain.model.queries.GetInspectionRecordByIdQuery;

import java.util.Optional;

/**
 * Inspection Record Query Service
 * <p>
 * Interface for querying inspection records.
 * </p>
 *
 * @author [Your Name]
 */
public interface InspectionRecordQueryService {
    /**
     * Handles the get inspection record by ID query
     *
     * @param query the query containing the inspection record ID
     * @return an Optional containing the inspection record if found
     */
    Optional<InspectionRecord> handle(GetInspectionRecordByIdQuery query);

    /**
     * Handles the exists inspection record by vehicle code and date query
     *
     * @param query the query containing vehicle code and date
     * @return true if exists, false otherwise
     */
    boolean handle(ExistsInspectionRecordByVehicleCodeAndDateQuery query);
}

