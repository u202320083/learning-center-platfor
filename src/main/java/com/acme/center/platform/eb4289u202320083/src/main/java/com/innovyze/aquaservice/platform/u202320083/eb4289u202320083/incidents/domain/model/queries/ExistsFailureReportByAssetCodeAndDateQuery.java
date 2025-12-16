package com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.domain.model.queries;

import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.shared.domain.model.valueobjects.AssetCode;

import java.time.LocalDate;

public record ExistsFailureReportByAssetCodeAndDateQuery(AssetCode assetCode, String failureType, LocalDate date) {

    public ExistsFailureReportByAssetCodeAndDateQuery {
        if (assetCode == null) {
            throw new IllegalArgumentException("assetCode cannot be null");
        }
        if (failureType == null || failureType.isBlank()) {
            throw new IllegalArgumentException("failureType cannot be null or blank");
        }
        if (date == null) {
            throw new IllegalArgumentException("date cannot be null");
        }
    }
}

