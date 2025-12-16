package com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.application.internal.commandservices;

import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.application.internal.outboundservices.acl.ExternalRiskParameterService;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.domain.model.aggregates.FailureReport;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.domain.model.commands.CreateFailureReportCommand;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.domain.model.queries.ExistsFailureReportByAssetCodeAndDateQuery;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.domain.services.FailureReportCommandService;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.domain.services.FailureReportQueryService;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.infrastructure.persistence.jpa.repositories.FailureReportRepository;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.shared.domain.model.valueobjects.AssetCode;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

/**
 * Implementation of the FailureReportCommandService interface.
 * <p>This class is responsible for handling the commands related to the FailureReport aggregate. It requires a FailureReportRepository, a FailureReportQueryService and an ExternalRiskParameterService.</p>
 * @see FailureReportCommandService
 * @see FailureReportRepository
 * @see FailureReportQueryService
 * @see ExternalRiskParameterService
 */
@Service
public class FailureReportCommandServiceImpl implements FailureReportCommandService {
    private final FailureReportRepository failureReportRepository;
    private final FailureReportQueryService failureReportQueryService;
    private final ExternalRiskParameterService externalRiskParameterService;

    /**
     * Constructor of the class.
     * @param failureReportRepository the repository to be used by the class.
     * @param failureReportQueryService the query service to be used by the class.
     * @param externalRiskParameterService the service to be used by the class.
     */
    public FailureReportCommandServiceImpl(
            FailureReportRepository failureReportRepository,
            FailureReportQueryService failureReportQueryService,
            ExternalRiskParameterService externalRiskParameterService) {
        this.failureReportRepository = failureReportRepository;
        this.failureReportQueryService = failureReportQueryService;
        this.externalRiskParameterService = externalRiskParameterService;
    }

    // inherit javadoc
    @Override
    public Optional<FailureReport> handle(CreateFailureReportCommand command) {
        // Validate that reportedAt is not greater than current date/time
        LocalDateTime now = LocalDateTime.now();
        if (command.reportedAt().isAfter(now)) {
            throw new IllegalArgumentException("reportedAt cannot be greater than current date and time");
        }

        // Validate that resolvedAt (if present) is not before reportedAt
        if (command.resolvedAt() != null && command.resolvedAt().isBefore(command.reportedAt())) {
            throw new IllegalArgumentException("resolvedAt cannot be before reportedAt date");
        }

        // Validate that no duplicate failure report exists (same assetCode + failureType on same day)
        var assetCode = new AssetCode(command.assetCode());
        var reportedDate = command.reportedAt().toLocalDate();
        var existsQuery = new ExistsFailureReportByAssetCodeAndDateQuery(assetCode, command.failureType(), reportedDate);
        
        if (failureReportQueryService.handle(existsQuery)) {
            throw new IllegalArgumentException(
                    String.format("A failure report already exists for assetCode %s with failureType %s on date %s",
                            command.assetCode(), command.failureType(), reportedDate));
        }

        // Fetch risk parameter values from risks context
        var riskParameterValues = externalRiskParameterService.fetchRiskParameterValues(
                command.infrastructureType(), command.failureType());

        if (riskParameterValues.isEmpty()) {
            throw new IllegalArgumentException(
                    String.format("Risk parameter not found for infrastructureType %s and failureType %s",
                            command.infrastructureType(), command.failureType()));
        }

        // Create failure report
        var failureReport = new FailureReport(command);

        // Evaluate against risk parameters
        var values = riskParameterValues.get();
        double minImpactValue = values[0];
        double maxImpactValue = values[1];
        double severityThreshold = values[2];
        
        failureReport.evaluateAgainstFailureReport(minImpactValue, maxImpactValue, severityThreshold);

        // Save failure report first to get the ID
        var savedFailureReport = failureReportRepository.save(failureReport);
        
        // If FLAGGED, emit event first (while state is still FLAGGED), then mark as EVALUATED
        if (savedFailureReport.getState().toString().equals("FLAGGED")) {
            savedFailureReport.emitIncidentEvaluatedEventIfFlagged(severityThreshold);
            savedFailureReport.markAsEvaluated();
            // Save again to publish the domain event and persist EVALUATED state
            savedFailureReport = failureReportRepository.save(savedFailureReport);
        }
        
        return Optional.of(savedFailureReport);
    }
}
