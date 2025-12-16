package com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.application.internal.eventhandlers;

import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.application.internal.outboundservices.acl.ExternalEmergencyService;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.domain.model.events.IncidentEvaluatedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Event handler for the IncidentEvaluatedEvent.
 */
@Service
public class IncidentEvaluatedEventHandler {
    private final ExternalEmergencyService externalEmergencyService;

    /**
     * Constructor.
     *
     * @param externalEmergencyService the service to create evacuation orders
     * @see ExternalEmergencyService
     */
    public IncidentEvaluatedEventHandler(ExternalEmergencyService externalEmergencyService) {
        this.externalEmergencyService = externalEmergencyService;
    }

    /**
     * Handles the IncidentEvaluatedEvent.
     * <p>
     *     Updates the failure report state to EVALUATED when an incident is evaluated.
     *     If the reported impact value exceeds the severity threshold, creates an evacuation order
     *     with the appropriate priority based on the excess percentage.
     * </p>
     *
     * @param event The {@link IncidentEvaluatedEvent} event
     */
    @EventListener
    public void on(IncidentEvaluatedEvent event) {
        var reportedImpactValue = event.getReportedImpactValue();
        var severityThreshold = event.getSeverityThreshold();

        if (reportedImpactValue > severityThreshold) {
            var excessPercentage = calculateExcessPercentage(reportedImpactValue, severityThreshold);
            var priority = determinePriority(excessPercentage);
            var validUntil = calculateValidUntil(priority);
            var affectedZones = calculateAffectedZones(excessPercentage);
            var reason = generateReason(event.getFailureType(), event.getInfrastructureType(), reportedImpactValue, excessPercentage);

            externalEmergencyService.createEvacuationOrder(
                    event.getAssetCode(),
                    affectedZones,
                    reason,
                    priority,
                    LocalDateTime.now(),
                    validUntil
            );
        }
    }

    private double calculateExcessPercentage(Double reportedImpactValue, Double severityThreshold) {
        if (severityThreshold == 0.0) {
            return 0.0;
        }
        return ((reportedImpactValue - severityThreshold) / severityThreshold) * 100.0;
    }

    private String determinePriority(double excessPercentage) {
        if (excessPercentage > 15.0) {
            return "URGENT";
        } else if (excessPercentage > 5.0) {
            return "HIGH";
        } else {
            return "MEDIUM";
        }
    }

    private LocalDateTime calculateValidUntil(String priority) {
        var issuedAt = LocalDateTime.now();
        return switch (priority) {
            case "URGENT" -> issuedAt.plusHours(72);
            case "HIGH" -> issuedAt.plusHours(48);
            default -> issuedAt.plusHours(24);
        };
    }

    private List<String> calculateAffectedZones(double excessPercentage) {
        if (excessPercentage > 15.0) {
            return List.of("Zone A", "Zone B", "Zone C");
        } else {
            return List.of("Zone A");
        }
    }

    private String generateReason(String failureType, String infrastructureType, Double reportedImpactValue, double excessPercentage) {
        return String.format("%s failure in %s with impact value %.1f exceeding threshold by %.1f%%",
                failureType, infrastructureType, reportedImpactValue, excessPercentage);
    }
}

