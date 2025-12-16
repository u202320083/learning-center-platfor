package com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.domain.model.events;

import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.shared.domain.model.valueobjects.AssetCode;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

import java.time.LocalDateTime;

@Getter
public class IncidentEvaluatedEvent extends ApplicationEvent {
    private final Long failureReportId;
    private final String infrastructureType;
    private final AssetCode assetCode;
    private final String state;
    private final String failureType;
    private final LocalDateTime reportedAt;
    private final LocalDateTime resolvedAt;
    private final Double reportedImpactValue;
    private final Double severityThreshold;

    public IncidentEvaluatedEvent(Object source, Long failureReportId,
                                  AssetCode assetCode, String state,
                                  String failureType, LocalDateTime reportedAt,
                                  LocalDateTime resolvedAt, Double reportedImpactValue,
                                  String infrastructureType, Double severityThreshold){
        super(source);
        this.failureReportId = failureReportId;
        this.assetCode = assetCode;
        this.state = state;
        this.failureType = failureType;
        this.reportedAt = reportedAt;
        this.resolvedAt = resolvedAt;
        this.reportedImpactValue = reportedImpactValue;
        this.infrastructureType = infrastructureType;
        this.severityThreshold = severityThreshold;
    }
}


