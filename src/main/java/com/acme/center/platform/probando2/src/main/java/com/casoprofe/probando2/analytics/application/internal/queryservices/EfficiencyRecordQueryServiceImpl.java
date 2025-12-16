package com.casoprofe.probando2.analytics.application.internal.queryservices;

import com.casoprofe.probando2.analytics.domain.model.queries.ExistsEfficiencyRecordByVinAndDateQuery;
import com.casoprofe.probando2.analytics.domain.services.EfficiencyRecordQueryService;
import com.casoprofe.probando2.analytics.infrastructure.persistence.jpa.repositories.EfficiencyRecordRepository;
import org.springframework.stereotype.Service;

import java.time.ZoneId;
import java.util.Date;

/**
 * Efficiency Record Query Service Implementation
 * <p>
 * Implementation of {@link EfficiencyRecordQueryService} to handle efficiency record queries.
 * </p>
 *
 * @author Carlos Flores
 */
@Service
public class EfficiencyRecordQueryServiceImpl implements EfficiencyRecordQueryService {

    private final EfficiencyRecordRepository efficiencyRecordRepository;

    /**
     * Constructor
     *
     * @param efficiencyRecordRepository the efficiency record repository
     */
    public EfficiencyRecordQueryServiceImpl(EfficiencyRecordRepository efficiencyRecordRepository) {
        this.efficiencyRecordRepository = efficiencyRecordRepository;
    }

    /**
     * Handles the exists efficiency record by VIN and date query
     *
     * @param query the query
     * @return true if an efficiency record exists for the given VIN and date
     */
    @Override
    public boolean handle(ExistsEfficiencyRecordByVinAndDateQuery query) {
        var startOfDay = Date.from(query.date().atStartOfDay(ZoneId.systemDefault()).toInstant());
        var endOfDay = Date.from(query.date().plusDays(1).atStartOfDay(ZoneId.systemDefault()).toInstant());

        return efficiencyRecordRepository.existsByFirstStudentBusVinAndCalculatedAtBetween(
                query.firstStudentBusVin(),
                startOfDay,
                endOfDay
        );
    }
}

