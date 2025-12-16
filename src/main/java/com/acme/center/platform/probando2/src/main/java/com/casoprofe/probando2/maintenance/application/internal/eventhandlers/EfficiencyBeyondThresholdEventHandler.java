package com.casoprofe.probando2.maintenance.application.internal.eventhandlers;

import com.casoprofe.probando2.analytics.domain.model.events.EfficiencyBeyondThresholdEvent;
import com.casoprofe.probando2.maintenance.domain.model.commands.CreateIssueCommand;
import com.casoprofe.probando2.maintenance.domain.model.valueobjects.IssueType;
import com.casoprofe.probando2.maintenance.domain.services.IssueCommandService;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

/**
 * Event handler for EfficiencyBeyondThresholdEvent
 * <p>
 * This handler creates an issue when an efficiency record has an averageKmPerGallon
 * value outside the acceptable threshold range.
 * </p>
 *
 * @author Carlos Flores
 */
@Service
public class EfficiencyBeyondThresholdEventHandler {

    private final IssueCommandService issueCommandService;

    /**
     * Constructor
     *
     * @param issueCommandService the issue command service
     */
    public EfficiencyBeyondThresholdEventHandler(IssueCommandService issueCommandService) {
        this.issueCommandService = issueCommandService;
    }

    /**
     * Handles the EfficiencyBeyondThresholdEvent
     * <p>
     * Creates an issue with issueType = FUEL_EFFICIENCY for the bus VIN.
     * </p>
     *
     * @param event the EfficiencyBeyondThresholdEvent
     */
    @EventListener
    public void on(EfficiencyBeyondThresholdEvent event) {
        var createCommand = new CreateIssueCommand(
                event.getFirstStudentBusVin(),
                IssueType.FUEL_EFFICIENCY
        );
        issueCommandService.handle(createCommand);
    }
}

