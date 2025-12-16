package com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.infrastructure.persistence.jpa.repositories;

import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.domain.model.aggregates.FailureReport;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.shared.domain.model.valueobjects.AssetCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;


@Repository
public interface FailureReportRepository extends JpaRepository<FailureReport, Long> {

    boolean existsByAssetCodeAndFailureTypeAndReportedAtBetween(
            AssetCode assetCode, 
            String failureType, 
            LocalDateTime start, 
            LocalDateTime end
    );
}

