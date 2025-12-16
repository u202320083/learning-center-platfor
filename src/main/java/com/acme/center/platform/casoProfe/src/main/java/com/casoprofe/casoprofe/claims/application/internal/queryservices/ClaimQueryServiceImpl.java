package com.casoprofe.casoprofe.claims.application.internal.queryservices;

import com.casoprofe.casoprofe.claims.domain.model.aggregates.Claim;
import com.casoprofe.casoprofe.claims.domain.model.queries.ExistsClaimByMedicineIdAndActionTypeAndLegalTypeQuery;
import com.casoprofe.casoprofe.claims.domain.model.queries.GetClaimByIdQuery;
import com.casoprofe.casoprofe.claims.domain.services.ClaimQueryService;
import com.casoprofe.casoprofe.claims.infrastructure.persistence.jpa.repositories.ClaimRepository;
import com.casoprofe.casoprofe.shared.domain.model.valueobjects.MedicineId;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Implementation of the ClaimQueryService interface.
 * @summary
 * This class is responsible for handling claim-related queries.
 * @see ClaimQueryService
 * @see ClaimRepository
 * @since 1.0
 */
@Service
public class ClaimQueryServiceImpl implements ClaimQueryService {
    private final ClaimRepository claimRepository;

    /**
     * Constructor.
     *
     * @param claimRepository the claim repository
     * @see ClaimRepository
     */
    public ClaimQueryServiceImpl(ClaimRepository claimRepository) {
        this.claimRepository = claimRepository;
    }

    // inherited javadoc
    @Override
    public Optional<Claim> handle(GetClaimByIdQuery query) {
        return claimRepository.findById(query.claimId());
    }

    // inherited javadoc
    @Override
    public boolean handle(ExistsClaimByMedicineIdAndActionTypeAndLegalTypeQuery query) {
        // Convert String medicineId to MedicineId value object
        var medicineId = new MedicineId(query.medicineId());
        return claimRepository.existsByMedicineIdAndActionTypeAndLegalType(medicineId, query.actionType(), query.legalType());
    }
}

