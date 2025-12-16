package com.examen1.regulations.domain.model.aggregates;


import com.examen1.shared.domain.model.aggregates.AuditableAbstractAggregateRoot;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Getter;

@Entity
@Getter
public class SafetyStandard extends AuditableAbstractAggregateRoot<SafetyStandard> {

    @Column(nullable = false)
    private String infrastructureType;

    @Column(nullable = false)
    private String parameter;

    @Column(nullable = false)
    private Double minAcceptableValue;

    @Column(nullable = false)
    private Double maxAcceptableValue;

    public SafetyStandard() {
    }

    public SafetyStandard(String infrastructureType, String parameter, Double minAcceptableValue, Double maxAcceptableValue) {
        if  (infrastructureType == null || infrastructureType.isBlank()) {
            throw new IllegalArgumentException("infrastructureType cannot be null or empty");
        }
        if  (parameter == null || parameter.isBlank()) {
            throw new IllegalArgumentException("parameter cannot be null or empty");
        }
        if   (minAcceptableValue == null){
            throw new IllegalArgumentException("minAcceptableValue cannot be null");
        }
        if   (maxAcceptableValue == null){
            throw new IllegalArgumentException("maxAcceptableValue cannot be null");
        }
        if    (minAcceptableValue > maxAcceptableValue){
            throw new IllegalArgumentException("minAcceptableValue cannot be greater than maxAcceptableValue");
        }
        this.infrastructureType = infrastructureType;
        this.parameter = parameter;
        this.minAcceptableValue = minAcceptableValue;
        this.maxAcceptableValue = maxAcceptableValue;
    }
    public boolean isValueWithinRange(Double measuredValue){
        if   (measuredValue == null ){
            return false;
        }
        return measuredValue >= minAcceptableValue && measuredValue <= maxAcceptableValue;
    }

    public double calculateDeviationPercentage(Double measuredValue){
        if   (measuredValue == null ){
            return 0;
        }
        double range = maxAcceptableValue - minAcceptableValue;
        if   (range == 0){
            return 0.0;
        }
        if (measuredValue < minAcceptableValue){
            return ((measuredValue - minAcceptableValue) / range) * 100.0;
        } else if (measuredValue > maxAcceptableValue){
            return ((measuredValue - maxAcceptableValue) / range) * 100.0;
        }
        return 0.0;

    }
}
