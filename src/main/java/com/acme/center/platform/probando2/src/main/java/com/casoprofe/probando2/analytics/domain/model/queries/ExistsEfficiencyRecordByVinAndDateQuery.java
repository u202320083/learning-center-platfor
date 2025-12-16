package com.casoprofe.probando2.analytics.domain.model.queries;

import com.casoprofe.probando2.shared.domain.model.valueobjects.FirstStudentBusVin;

import java.time.LocalDate;

/**
 * Query to check if an efficiency record exists for a given VIN and date
 *
 * @param firstStudentBusVin the bus VIN
 * @param date the date to check
 * @author Carlos Flores
 */
public record ExistsEfficiencyRecordByVinAndDateQuery(
        FirstStudentBusVin firstStudentBusVin,
        LocalDate date
) {
}

