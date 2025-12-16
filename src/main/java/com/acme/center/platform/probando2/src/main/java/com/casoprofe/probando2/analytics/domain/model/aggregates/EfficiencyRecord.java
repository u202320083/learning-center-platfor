package com.casoprofe.probando2.analytics.domain.model.aggregates;

import com.casoprofe.probando2.analytics.domain.model.commands.CreateEfficiencyRecordCommand;
import com.casoprofe.probando2.analytics.domain.model.events.EfficiencyBeyondThresholdEvent;
import com.casoprofe.probando2.shared.domain.model.aggregates.AuditableAbstractAggregateRoot;
import com.casoprofe.probando2.shared.domain.model.valueobjects.FirstStudentBusVin;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import lombok.Getter;

import java.util.Date;

/**
 * EfficiencyRecord Aggregate Root
 * <p>
 * Represents a fuel efficiency record for a bus in the FIRSTstudent fleet.
 * Each record contains the average kilometers per gallon for a specific bus
 * and fuel tank type.
 * </p>
 *
 * @author Carlos Flores
 */
@Getter
@Entity
public class EfficiencyRecord extends AuditableAbstractAggregateRoot<EfficiencyRecord> {

    @Embedded
    @Column(name = "first_student_bus_vin", nullable = false)
    private FirstStudentBusVin firstStudentBusVin;

    @Column(nullable = false, length = 1)
    private String fuelTankType;

    @Column(nullable = false)
    private Double averageKmPerGallon;

    @Column(nullable = false)
    private Date calculatedAt;

    /**
     * Default constructor required by JPA
     */
    public EfficiencyRecord() {
    }

    /**
     * Constructor from CreateEfficiencyRecordCommand
     *
     * @param command the command containing efficiency record data
     */
    public EfficiencyRecord(CreateEfficiencyRecordCommand command) {
        this.firstStudentBusVin = new FirstStudentBusVin(command.firstStudentBusVin());
        this.fuelTankType = command.fuelTankType();
        this.averageKmPerGallon = command.averageKmPerGallon();
        this.calculatedAt = command.calculatedAt();
    }

    /**
     * Evaluates the efficiency record against threshold values
     * <p>
     * If the averageKmPerGallon is outside the acceptable range,
     * an EfficiencyBeyondThresholdEvent is emitted.
     * </p>
     *
     * @param minAverage the minimum acceptable average
     * @param maxAverage the maximum acceptable average
     */
    public void evaluateAgainstThreshold(Double minAverage, Double maxAverage) {
        if (averageKmPerGallon < minAverage || averageKmPerGallon > maxAverage) {
            // Emit event for issue creation
            this.addDomainEvent(new EfficiencyBeyondThresholdEvent(
                    this,
                    firstStudentBusVin.firstStudentBusVin()
            ));
        }
    }

    /**
     * Gets the firstStudentBusVin as a String
     *
     * @return the VIN as a string
     */
    public String getFirstStudentBusVinAsString() {
        return firstStudentBusVin.firstStudentBusVin();
    }
}

