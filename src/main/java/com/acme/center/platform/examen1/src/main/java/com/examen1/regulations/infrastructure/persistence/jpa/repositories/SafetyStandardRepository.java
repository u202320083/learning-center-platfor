package com.examen1.regulations.infrastructure.persistence.jpa.repositories;

import com.examen1.regulations.domain.model.aggregates.SafetyStandard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SafetyStandardRepository extends JpaRepository<SafetyStandard,Long> {

    boolean existsByInfrastructureTypeAndParameter(String infrastructureType, String parameter);

    Optional<SafetyStandard> findByInfrastructureTypeAndParameter(String infrastructureType, String parameter);
}
