package com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.risks.infrastructure.persistence.jpa.repositories;

import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.risks.domain.model.aggregate.RiskParameter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * RiskParameterRepository
 * <p>This interface is used to interact with the database and perform CRUD and business command and query supporting operations on the RiskParameter entity.</p>
 */
@Repository
public interface RiskParameterRepository extends JpaRepository<RiskParameter, Long> {
    /**
     * This method is used to check if a risk parameter exists by its infrastructure type and failure type.
     * @param infrastructureType The infrastructure type of the risk parameter.
     * @param failureType The failure type of the risk parameter.
     * @return A boolean indicating if the risk parameter exists.
     */
    boolean existsByInfrastructureTypeAndFailureType(String infrastructureType, String failureType);
    /**
     * This method is used to find a risk parameter by its infrastructure type and failure type.
     * @param infrastructureType The infrastructure type of the risk parameter.
     * @param failureType The failure type of the risk parameter.
     * @return An optional of the risk parameter.
     */
    Optional<RiskParameter> findByInfrastructureTypeAndFailureType(String infrastructureType, String failureType);
}
