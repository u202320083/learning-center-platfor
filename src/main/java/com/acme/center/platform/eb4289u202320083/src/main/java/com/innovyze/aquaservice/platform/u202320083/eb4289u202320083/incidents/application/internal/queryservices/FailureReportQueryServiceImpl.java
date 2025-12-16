package com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.application.internal.queryservices;

import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.domain.model.aggregates.FailureReport;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.domain.model.queries.ExistsFailureReportByAssetCodeAndDateQuery;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.domain.model.queries.GetFailureReportByIdQuery;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.domain.services.FailureReportQueryService;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.infrastructure.persistence.jpa.repositories.FailureReportRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Optional;

/**
 * Implementation of the FailureReportQueryService interface.
 */
@Service
public class FailureReportQueryServiceImpl implements FailureReportQueryService {
    private final FailureReportRepository failureReportRepository;

    /**
     * Constructor.
     *
     * @param failureReportRepository the failure report repository
     * @see FailureReportRepository
     */
    public FailureReportQueryServiceImpl(FailureReportRepository failureReportRepository) {
        this.failureReportRepository = failureReportRepository;
    }

    // inherit javadoc
    @Override
    public Optional<FailureReport> handle(GetFailureReportByIdQuery query) {
        return failureReportRepository.findById(query.failureReportId());
    }

    // inherit javadoc
    @Override
    public boolean handle(ExistsFailureReportByAssetCodeAndDateQuery query) {
        var assetCode = query.assetCode();
        var failureType = query.failureType();
        var date = query.date();
        
        // Calculate start and end of the day
        var startOfDay = LocalDateTime.of(date, LocalTime.MIN);
        var endOfDay = LocalDateTime.of(date, LocalTime.MAX);
        
        return failureReportRepository.existsByAssetCodeAndFailureTypeAndReportedAtBetween(
                assetCode, failureType, startOfDay, endOfDay);
    }
}

