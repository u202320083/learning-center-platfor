package com.examen1.inspections.domain.model.aggregate;

import com.examen1.inspections.domain.model.commands.CreateInspectionRecordCommand;
import com.examen1.inspections.domain.model.events.MaintenanceTaskRequiredEvent;
import com.examen1.inspections.domain.model.valueobjects.InspectionState;
import com.examen1.shared.domain.model.aggregates.AuditableAbstractAggregateRoot;
import com.examen1.shared.domain.model.valueobjects.VehicleCode;
import jakarta.persistence.*;
import lombok.Getter;

import java.time.LocalDateTime;

@Entity
@Getter
public class InspectionRecord extends AuditableAbstractAggregateRoot<InspectionRecord> {

    @Embedded
    @Column(name = "vehicle_code", nullable = false)
    private VehicleCode vehicleCode;

    @Column(nullable = false)
    private String infrastructureType;

    @Column(nullable = false)
    private String parameter;

    @Column(nullable = false)
    private Double measuredValue;

    @Enumerated(EnumType.ORDINAL)
    @Column(nullable = false)
    private InspectionState state;

    @Column(nullable = false)
    private LocalDateTime inspectedAt;

    /**
     * Default constructor
     */
    public InspectionRecord() {
    }

    /**
     * Constructor with a CreateInspectionRecordCommand
     * <p>
     * Creates an inspection record from the command. The command already contains all validations.
     * The state is initialized as ACCEPTED by default and will be updated when
     * {@link #evaluateAgainstSafetyStandard(Double, Double)} is called.
     * </p>
     *
     * @param command the command to create the inspection record
     * @see CreateInspectionRecordCommand
     */
    public InspectionRecord(CreateInspectionRecordCommand command) {
        this.vehicleCode = new VehicleCode(command.vehicleCode());
        this.infrastructureType = command.infrastructureType();
        this.parameter = command.parameter();
        this.measuredValue = command.measuredValue();
        this.inspectedAt = command.inspectedAt();
        this.state = InspectionState.ACCEPTED; // Default state, will be updated if value is out of range
    }

    /**
     * Evaluates the inspection record against safety standards
     * <p>
     * This method checks if the measured value is within the acceptable range defined by the safety standard.
     * If the value is outside the range, it updates the state and emits a MaintenanceTaskRequiredEvent.
     * </p>
     *
     * @param minAcceptableValue the minimum acceptable value from the safety standard
     * @param maxAcceptableValue the maximum acceptable value from the safety standard
     */
    public void evaluateAgainstSafetyStandard(Double minAcceptableValue, Double maxAcceptableValue) {
        if (measuredValue < minAcceptableValue || measuredValue > maxAcceptableValue) {
            // Determine state based on severity
            double range = maxAcceptableValue - minAcceptableValue;
            double deviation = Math.abs(measuredValue < minAcceptableValue
                    ? measuredValue - minAcceptableValue
                    : measuredValue - maxAcceptableValue);
            double deviationPercentage = (deviation / range) * 100.0;

            if (deviationPercentage > 10.0) {
                this.state = InspectionState.REJECTED;
            } else {
                this.state = InspectionState.FLAGGED;
            }

            // Emit event for maintenance task creation
            this.registerEvent(new MaintenanceTaskRequiredEvent(this, getId(), vehicleCode, parameter, measuredValue,
                    minAcceptableValue, maxAcceptableValue, inspectedAt));
        } else {
            this.state = InspectionState.ACCEPTED;
        }
    }

    /**
     * Gets the vehicle code as a string
     *
     * @return the vehicle code as a string
     */
    public String getVehicleCodeAsString() {
        return vehicleCode.vehicleCode();
    }
}
