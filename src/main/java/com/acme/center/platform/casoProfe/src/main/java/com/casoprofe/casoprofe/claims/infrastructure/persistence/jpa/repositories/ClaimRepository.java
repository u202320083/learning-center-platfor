package com.casoprofe.casoprofe.claims.infrastructure.persistence.jpa.repositories;

import com.casoprofe.casoprofe.claims.domain.model.aggregates.Claim;
import com.casoprofe.casoprofe.shared.domain.model.valueobjects.MedicineId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * ClaimRepository
 * <p>This interface is used to interact with the database and perform CRUD and business command and query supporting operations on the Claim entity.</p>
 * @see Claim
 * @since 1.0
 */
@Repository
public interface ClaimRepository extends JpaRepository<Claim, Long> {
    /**
     * This method is used to check if a claim exists with the same medicineId, actionType, and legalType.
     * @param medicineId The medicine identifier.
     * @param actionType The action type.
     * @param legalType The legal type.
     * @return A boolean indicating if a claim exists with the given combination.
     * @see MedicineId
     */
    boolean existsByMedicineIdAndActionTypeAndLegalType(MedicineId medicineId, String actionType, String legalType);
}

