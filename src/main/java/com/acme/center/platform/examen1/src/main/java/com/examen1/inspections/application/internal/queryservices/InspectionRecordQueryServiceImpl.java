package com.examen1.inspections.application.internal.queryservices;

import com.examen1.inspections.domain.model.aggregate.InspectionRecord;
import com.examen1.inspections.domain.model.queries.ExistsInspectionRecordByVehicleCodeAndDateQuery;
import com.examen1.inspections.domain.model.queries.GetInspectionRecordByIdQuery;
import com.examen1.inspections.domain.services.InspectionRecordQueryService;
import com.examen1.inspections.infrastructure.persistence.jpa.repositories.InspectionRecordRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Optional;

/**
 * Implementation of the InspectionRecordQueryService interface
 * <p>
 * This class is responsible for handling queries related to the InspectionRecord aggregate.
 * </p>
 *
 * @author [Your Name]
 */
@Service
public class InspectionRecordQueryServiceImpl implements InspectionRecordQueryService {
    private final InspectionRecordRepository inspectionRecordRepository;

    /**
     * Constructor
     *
     * @param inspectionRecordRepository the repository to be used by the class
     */
    public InspectionRecordQueryServiceImpl(InspectionRecordRepository inspectionRecordRepository) {
        this.inspectionRecordRepository = inspectionRecordRepository;
    }

    /**
     * Handles the get inspection record by ID query
     *
     * @param query the query containing the inspection record ID
     * @return an Optional containing the inspection record if found
     */
    @Override
    public Optional<InspectionRecord> handle(GetInspectionRecordByIdQuery query) {
        return inspectionRecordRepository.findById(query.inspectionRecordId());
    }

    /**
     * Handles the exists inspection record by vehicle code and date query
     * <p>
     * Checks if an inspection record exists for the given vehicle code on the specified date.
     * The date comparison is done by checking if the inspectedAt timestamp falls within
     * the start and end of the given date.
     * </p>
     *
     * @param query the query containing vehicle code and date
     * @return true if exists, false otherwise
     */
    @Override
    public boolean handle(ExistsInspectionRecordByVehicleCodeAndDateQuery query) {
        var vehicleCode = query.vehicleCode();
        var date = query.date();
        
        // Calculate start and end of the day
        var startOfDay = LocalDateTime.of(date, LocalTime.MIN);
        var endOfDay = LocalDateTime.of(date, LocalTime.MAX);
        
        return inspectionRecordRepository.existsByVehicleCodeAndInspectedAtBetween(
                vehicleCode, startOfDay, endOfDay);
    }
}

