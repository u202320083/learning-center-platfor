package com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.risks.domain.model.aggregate;

import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.shared.domain.model.aggregates.AuditableAbstractAggregateRoot;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Getter;

/**
 * RiskParameter aggregate root
 * @summary
 * This aggregate root represents a risk parameter.
 * A risk parameter defines the impact value ranges and severity thresholds for different infrastructure types and failure types.
 * @since 1.0
 */
@Getter
@Entity
public class RiskParameter extends AuditableAbstractAggregateRoot<RiskParameter> {
    @Column(nullable = false)
    private String infrastructureType;

    @Column(nullable = false)
    private String failureType;

    @Column(nullable = false)
    private Double minImpactValue;

    @Column(nullable = false)
    private Double maxImpactValue;

    @Column(nullable = false)
    private Double severityThreshold;

    /**
     * Create a new risk parameter
     */
    public RiskParameter() {
    }

    /**
     * Create a new risk parameter with the given values
     * @param infrastructureType the infrastructure type
     * @param failureType the failure type
     * @param minImpactValue the minimum impact value
     * @param maxImpactValue the maximum impact value
     * @param severityThreshold the severity threshold
     */
    public RiskParameter(String infrastructureType, String failureType, Double minImpactValue, Double maxImpactValue, Double severityThreshold) {
        if (infrastructureType == null || infrastructureType.isBlank()) {
            throw new IllegalArgumentException("infrastructureType cannot be null or blank");
        }
        if (failureType == null || failureType.isBlank()) {
            throw new IllegalArgumentException("failureType cannot be null or blank");
        }
        if (minImpactValue == null) {
            throw new IllegalArgumentException("minImpactValue cannot be null");
        }
        if (maxImpactValue == null) {
            throw new IllegalArgumentException("maxImpactValue cannot be null");
        }
        if (severityThreshold == null) {
            throw new IllegalArgumentException("severityThreshold cannot be null");
        }
        if (minImpactValue > maxImpactValue) {
            throw new IllegalArgumentException("minImpactValue cannot be greater than maxImpactValue");
        }


        this.infrastructureType = infrastructureType;
        this.failureType = failureType;
        this.minImpactValue = minImpactValue;
        this.maxImpactValue = maxImpactValue;
        this.severityThreshold = severityThreshold;
    }

    /**
     * Check if a reported impact value is within the expected range
     * @param reportedImpactValue the reported impact value
     * @return true if the value is within range, false otherwise
     */
    public boolean isValueWithinRange(Double reportedImpactValue) {
        if   (reportedImpactValue == null ){
            return false;
        }
        return reportedImpactValue >= minImpactValue && reportedImpactValue <= maxImpactValue;
    }

    /**
     * Calculate the deviation percentage of a reported impact value
     * @param reportedImpactValue the reported impact value
     * @return the deviation percentage
     */
    public double calculateDeviationPercentage(Double reportedImpactValue) {
        if   (reportedImpactValue == null ){
            return 0;
        }
        double range = maxImpactValue - minImpactValue;
        if   (range == 0){
            return 0.0;
        }
        if (reportedImpactValue < minImpactValue){
            return ((reportedImpactValue - minImpactValue) / range) * 100.0;
        } else if(reportedImpactValue > maxImpactValue){
            return ((reportedImpactValue - maxImpactValue) / range) * 100.0;
        } else if(reportedImpactValue > severityThreshold){
            return ((reportedImpactValue - severityThreshold) / range) * 100.0;
        }

        return 0.0;
    }

    /**
     * Calculate the excess percentage over the severity threshold
     * @param reportedImpactValue the reported impact value
     * @return the excess percentage over the threshold
     */
    public double calculateExcessPercentageOverThreshold(Double reportedImpactValue) {
        if (reportedImpactValue == null) {
            return 0.0;
        }
        
        if (reportedImpactValue <= severityThreshold) {
            return 0.0;
        }
        
        if (severityThreshold == 0.0) {
            return 0.0;
        }
        
        return ((reportedImpactValue - severityThreshold) / severityThreshold) * 100.0;
    }
}

