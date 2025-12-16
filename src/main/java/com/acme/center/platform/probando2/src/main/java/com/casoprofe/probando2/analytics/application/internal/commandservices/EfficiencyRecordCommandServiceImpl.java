package com.casoprofe.probando2.analytics.application.internal.commandservices;

import com.casoprofe.probando2.analytics.application.internal.outboundservices.acl.ExternalMaintenanceService;
import com.casoprofe.probando2.analytics.domain.model.aggregates.EfficiencyRecord;
import com.casoprofe.probando2.analytics.domain.model.commands.CreateEfficiencyRecordCommand;
import com.casoprofe.probando2.analytics.domain.model.queries.ExistsEfficiencyRecordByVinAndDateQuery;
import com.casoprofe.probando2.analytics.domain.services.EfficiencyRecordCommandService;
import com.casoprofe.probando2.analytics.domain.services.EfficiencyRecordQueryService;
import com.casoprofe.probando2.analytics.infrastructure.persistence.jpa.repositories.EfficiencyRecordRepository;
import com.casoprofe.probando2.shared.domain.model.valueobjects.FirstStudentBusVin;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.ZoneId;
import java.util.Optional;

/**
 * Efficiency Record Command Service Implementation
 * <p>
 * Implementation of {@link EfficiencyRecordCommandService} to handle efficiency record commands.
 * </p>
 *
 * @author Carlos Flores
 */
@Service
public class EfficiencyRecordCommandServiceImpl implements EfficiencyRecordCommandService {

    private final EfficiencyRecordRepository efficiencyRecordRepository;
    private final EfficiencyRecordQueryService efficiencyRecordQueryService;
    private final ExternalMaintenanceService externalMaintenanceService;

    /**
     * Constructor
     *
     * @param efficiencyRecordRepository the efficiency record repository
     * @param efficiencyRecordQueryService the efficiency record query service
     * @param externalMaintenanceService the external maintenance service
     */
    public EfficiencyRecordCommandServiceImpl(
            EfficiencyRecordRepository efficiencyRecordRepository,
            EfficiencyRecordQueryService efficiencyRecordQueryService,
            ExternalMaintenanceService externalMaintenanceService) {
        this.efficiencyRecordRepository = efficiencyRecordRepository;
        this.efficiencyRecordQueryService = efficiencyRecordQueryService;
        this.externalMaintenanceService = externalMaintenanceService;
    }

    /**
     * Handles the create efficiency record command
     * <p>
     * Creates a new efficiency record and evaluates it against thresholds.
     * If a duplicate efficiency record exists for the same VIN on the same day,
     * an exception is thrown. If the averageKmPerGallon is outside the threshold range,
     * an EfficiencyBeyondThresholdEvent is emitted.
     * </p>
     *
     * @param command the create command
     * @return an Optional containing the created efficiency record
     * @throws IllegalArgumentException if a duplicate efficiency record exists
     * @throws IllegalArgumentException if threshold is not found for the fuel tank type
     */
    @Override
    @Transactional
    public Optional<EfficiencyRecord> handle(CreateEfficiencyRecordCommand command) {
        // Check for duplicate efficiency record (same VIN on the same day)
        var busVin = new FirstStudentBusVin(command.firstStudentBusVin());
        var calculatedDate = command.calculatedAt().toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDate();
        var existsQuery = new ExistsEfficiencyRecordByVinAndDateQuery(busVin, calculatedDate);

        if (efficiencyRecordQueryService.handle(existsQuery)) {
            throw new IllegalArgumentException(
                    "Efficiency record already exists for firstStudentBusVin %s on date %s"
                            .formatted(command.firstStudentBusVin(), calculatedDate));
        }

        // Fetch threshold values from maintenance context
        var thresholdValues = externalMaintenanceService.fetchThresholdValues(command.fuelTankType());

        if (thresholdValues.isEmpty()) {
            throw new IllegalArgumentException(
                    "Threshold not found for fuelTankType %s".formatted(command.fuelTankType()));
        }

        // Create efficiency record
        var efficiencyRecord = new EfficiencyRecord(command);

        // Evaluate against threshold (this may emit EfficiencyBeyondThresholdEvent)
        var values = thresholdValues.get();
        efficiencyRecord.evaluateAgainstThreshold(values[0], values[1]);

        try {
            // Save efficiency record (this will also publish domain events)
            var savedRecord = efficiencyRecordRepository.save(efficiencyRecord);
            return Optional.of(savedRecord);
        } catch (Exception e) {
            throw new IllegalArgumentException("Error saving efficiency record: %s".formatted(e.getMessage()));
        }
    }
}

