package com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.domain.services;

import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.domain.model.aggregates.FailureReport;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.domain.model.queries.ExistsFailureReportByAssetCodeAndDateQuery;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.domain.model.queries.GetFailureReportByIdQuery;

import java.util.Optional;

/**
 * FailureReportQueryService
 * Service that handles failure report queries
 */
public interface FailureReportQueryService {
    /**
     * Handle a get failure report by id query
     * @param query The get failure report by id query containing the failure report id
     * @return The failure report for the id
     * @see GetFailureReportByIdQuery
     */
    Optional<FailureReport> handle(GetFailureReportByIdQuery query);
    /**
     * Handle an exists failure report by asset code and date query
     * @param query The exists failure report by asset code and date query containing the asset code and date
     * @return true if exists, false otherwise
     * @see ExistsFailureReportByAssetCodeAndDateQuery
     */
    boolean handle(ExistsFailureReportByAssetCodeAndDateQuery query);
}

