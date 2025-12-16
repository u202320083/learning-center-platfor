package com.casoprofe.probando2.analytics.domain.model.events;

import lombok.Getter;
import org.springframework.context.ApplicationEvent;

/**
 * Efficiency Beyond Threshold Event
 * <p>
 * Event that is emitted when an efficiency record has an averageKmPerGallon
 * value outside the acceptable threshold range for its fuel tank type.
 * </p>
 *
 * @author Carlos Flores
 */
@Getter
public class EfficiencyBeyondThresholdEvent extends ApplicationEvent {

    private final String firstStudentBusVin;

    /**
     * Constructor
     *
     * @param source the source of the event (EfficiencyRecord)
     * @param firstStudentBusVin the bus VIN
     */
    public EfficiencyBeyondThresholdEvent(Object source, String firstStudentBusVin) {
        super(source);
        this.firstStudentBusVin = firstStudentBusVin;
    }
}

