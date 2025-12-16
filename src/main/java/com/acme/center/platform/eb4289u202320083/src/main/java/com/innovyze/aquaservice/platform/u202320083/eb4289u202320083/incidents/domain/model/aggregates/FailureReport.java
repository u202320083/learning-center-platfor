package com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.domain.model.aggregates;


import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.domain.model.commands.CreateFailureReportCommand;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.domain.model.events.IncidentEvaluatedEvent;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.domain.model.valueobjects.FailureReportState;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.shared.domain.model.aggregates.AuditableAbstractAggregateRoot;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.shared.domain.model.valueobjects.AssetCode;
import jakarta.persistence.*;
import lombok.Getter;

import java.time.LocalDateTime;

@Entity
@Getter
public class FailureReport extends AuditableAbstractAggregateRoot<FailureReport> {

    @Embedded
    @Column(name = "asset_code", nullable = false)
    private AssetCode assetCode;

    @Column(nullable = false)
    private String infrastructureType;

    @Column(nullable = false)
    private String failureType;

    @Column(nullable = false)
    private Double reportedImpactValue;

    @Enumerated(EnumType.ORDINAL)
    @Column(nullable = false)
    private FailureReportState state;

    @Column(nullable = false)
    private LocalDateTime reportedAt;

    @Column(nullable = true)
    private LocalDateTime resolvedAt;

    public FailureReport(){}

    public FailureReport(CreateFailureReportCommand command) {
        this.assetCode = new AssetCode(command.assetCode());
        this.infrastructureType = command.infrastructureType();
        this.failureType = command.failureType();
        this.reportedImpactValue = command.reportedImpactValue();
        this.reportedAt = command.reportedAt();
        this.state = FailureReportState.PENDING;
        this.resolvedAt = command.resolvedAt();
    }

    public void evaluateAgainstFailureReport(Double minImpactValue, Double maxImpactValue, Double severityThreshold) {
        boolean isOutOfRange = reportedImpactValue < minImpactValue || reportedImpactValue > maxImpactValue;
        boolean exceedsThreshold = reportedImpactValue > severityThreshold;
        
        if (isOutOfRange || exceedsThreshold) {
            this.state = FailureReportState.FLAGGED;
        } else {
            this.state = FailureReportState.ACCEPTED;
        }
    }

    /**
     * Emits the IncidentEvaluatedEvent if the state is FLAGGED.
     * This method should be called after the entity has been saved and has an ID.
     */
    public void emitIncidentEvaluatedEventIfFlagged(Double severityThreshold) {
        if (this.state == FailureReportState.FLAGGED && getId() != null) {
            this.registerEvent(new IncidentEvaluatedEvent(this, getId(), assetCode, state.toString(), failureType, reportedAt, resolvedAt, reportedImpactValue, infrastructureType, severityThreshold));
        }
    }


    public String getAssetCodeAsString() {
        return assetCode.assetCode();
    }

    /**
     * Updates the state of the failure report to EVALUATED.
     * This method is called by the event handler after the incident has been evaluated.
     */
    public void markAsEvaluated() {
        this.state = FailureReportState.EVALUATED;
    }
}



