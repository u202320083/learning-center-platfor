package com.casoprofe.casoprofe.classifications.infrastructure.persistence.jpa.repositories;

import com.casoprofe.casoprofe.classifications.domain.model.aggregates.Classification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * ClassificationRepository
 * <p>This interface is used to interact with the database and perform CRUD and business command and query supporting operations on the Classification entity.</p>
 * @see Classification
 * @since 1.0
 */
@Repository
public interface ClassificationRepository extends JpaRepository<Classification, Long> {
    /**
     * This method is used to check if a classification exists by its action type and legal type.
     * @param actionType The action type of the classification.
     * @param legalType The legal type of the classification.
     * @return A boolean indicating if the classification exists.
     */
    boolean existsByActionTypeAndLegalType(String actionType, String legalType);
}

