package com.examen1.inspections.domain.model.events;

import com.examen1.shared.domain.model.valueobjects.VehicleCode;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

import java.time.LocalDateTime;

/**
 * Maintenance Task Required Event
 * <p>
 * This event is emitted when an inspection record detects a measured value outside the acceptable range.
 * The event handler will create a maintenance task with the appropriate priority based on the deviation percentage.
 * </p>
 *
 * @author [Your Name]
 */
@Getter
public class MaintenanceTaskRequiredEvent extends ApplicationEvent {
    private final Long inspectionRecordId;
    private final VehicleCode vehicleCode;
    private final String parameter;
    private final Double measuredValue;
    private final Double minAcceptableValue;
    private final Double maxAcceptableValue;
    private final LocalDateTime inspectedAt;

    /**
     * MaintenanceTaskRequiredEvent Constructor
     *
     * @param source the source of the event (InspectionRecord)
     * @param inspectionRecordId the inspection record ID
     * @param vehicleCode the vehicle code
     * @param parameter the parameter name
     * @param measuredValue the measured value
     * @param minAcceptableValue the minimum acceptable value
     * @param maxAcceptableValue the maximum acceptable value
     * @param inspectedAt the date and time when the inspection was performed
     * @see ApplicationEvent
     */
    public MaintenanceTaskRequiredEvent(Object source, Long inspectionRecordId, VehicleCode vehicleCode,
                                        String parameter, Double measuredValue,
                                        Double minAcceptableValue, Double maxAcceptableValue,
                                        LocalDateTime inspectedAt) {
        super(source);
        this.inspectionRecordId = inspectionRecordId;
        this.vehicleCode = vehicleCode;
        this.parameter = parameter;
        this.measuredValue = measuredValue;
        this.minAcceptableValue = minAcceptableValue;
        this.maxAcceptableValue = maxAcceptableValue;
        this.inspectedAt = inspectedAt;
    }
}