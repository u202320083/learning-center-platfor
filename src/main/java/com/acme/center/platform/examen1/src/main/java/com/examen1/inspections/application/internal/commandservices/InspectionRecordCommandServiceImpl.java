package com.examen1.inspections.application.internal.commandservices;

import com.examen1.inspections.application.internal.outboundservices.acl.ExternalRegulationsService;
import com.examen1.inspections.domain.model.aggregate.InspectionRecord;
import com.examen1.inspections.domain.model.commands.CreateInspectionRecordCommand;
import com.examen1.inspections.domain.model.queries.ExistsInspectionRecordByVehicleCodeAndDateQuery;
import com.examen1.inspections.domain.services.InspectionRecordCommandService;
import com.examen1.inspections.domain.services.InspectionRecordQueryService;
import com.examen1.inspections.infrastructure.persistence.jpa.repositories.InspectionRecordRepository;
import com.examen1.shared.domain.model.valueobjects.VehicleCode;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * Implementation of the InspectionRecordCommandService interface
 * <p>
 * This class is responsible for handling commands related to the InspectionRecord aggregate.
 * It requires an InspectionRecordRepository and uses ExternalRegulationsService to fetch
 * safety standards for validation.
 * </p>
 *
 * @author [Your Name]
 */
@Service
public class InspectionRecordCommandServiceImpl implements InspectionRecordCommandService {
    private final InspectionRecordRepository inspectionRecordRepository;
    private final InspectionRecordQueryService inspectionRecordQueryService;
    private final ExternalRegulationsService externalRegulationsService;

    /**
     * Constructor
     *
     * @param inspectionRecordRepository the repository to be used by the class
     * @param inspectionRecordQueryService the query service to check for duplicates
     * @param externalRegulationsService the service to fetch safety standards
     */
    public InspectionRecordCommandServiceImpl(
            InspectionRecordRepository inspectionRecordRepository,
            InspectionRecordQueryService inspectionRecordQueryService,
            ExternalRegulationsService externalRegulationsService) {
        this.inspectionRecordRepository = inspectionRecordRepository;
        this.inspectionRecordQueryService = inspectionRecordQueryService;
        this.externalRegulationsService = externalRegulationsService;
    }

    /**
     * Handles the create inspection record command
     * <p>
     * Creates a new inspection record and evaluates it against safety standards.
     * If a duplicate inspection record exists for the same vehicle code on the same day,
     * an exception is thrown. If the measured value is outside acceptable range, a
     * MaintenanceTaskRequiredEvent is emitted.
     * </p>
     *
     * @param command the create command
     * @return an Optional containing the created inspection record
     * @throws IllegalArgumentException if a duplicate inspection record exists
     * @throws IllegalArgumentException if safety standard is not found
     */
    @Override
    @Transactional
    public Optional<InspectionRecord> handle(CreateInspectionRecordCommand command) {
        // Check for duplicate inspection record (same vehicleCode on the same day)
        var vehicleCode = new VehicleCode(command.vehicleCode());
        var inspectionDate = command.inspectedAt().toLocalDate();
        var existsQuery = new ExistsInspectionRecordByVehicleCodeAndDateQuery(vehicleCode, inspectionDate);
        
        if (inspectionRecordQueryService.handle(existsQuery)) {
            throw new IllegalArgumentException(
                    "Inspection record already exists for vehicleCode %s on date %s"
                            .formatted(command.vehicleCode(), inspectionDate));
        }

        // Fetch safety standard values from regulations context
        var safetyStandardValues = externalRegulationsService.fetchSafetyStandardValues(
                command.infrastructureType(), command.parameter());

        if (safetyStandardValues.isEmpty()) {
            throw new IllegalArgumentException(
                    "Safety standard not found for infrastructureType %s and parameter %s"
                            .formatted(command.infrastructureType(), command.parameter()));
        }

        // Create inspection record
        var inspectionRecord = new InspectionRecord(command);

        // Evaluate against safety standard
        var values = safetyStandardValues.get();
        inspectionRecord.evaluateAgainstSafetyStandard(values[0], values[1]);

        try {
            // Save inspection record (this will also publish domain events)
            var savedRecord = inspectionRecordRepository.save(inspectionRecord);
            return Optional.of(savedRecord);
        } catch (Exception e) {
            throw new IllegalArgumentException("Error saving inspection record: %s".formatted(e.getMessage()));
        }
    }
}

