package com.casoprofe.casoprofe.claims.domain.services;

import com.casoprofe.casoprofe.claims.domain.model.aggregates.Claim;
import com.casoprofe.casoprofe.claims.domain.model.queries.ExistsClaimByMedicineIdAndActionTypeAndLegalTypeQuery;
import com.casoprofe.casoprofe.claims.domain.model.queries.GetClaimByIdQuery;

import java.util.Optional;

/**
 * ClaimQueryService
 * Service that handles claim queries
 * @summary
 * This service interface defines the contract for handling claim-related queries.
 * It follows the CQRS pattern by separating query operations from command operations.
 * @since 1.0
 */
public interface ClaimQueryService {
    /**
     * Handle a get claim by id query
     * @param query The get claim by id query containing the claim id
     * @return The claim if found
     * @see GetClaimByIdQuery
     */
    Optional<Claim> handle(GetClaimByIdQuery query);
    
    /**
     * Handle a check if claim exists query
     * @param query The query containing medicineId, actionType, and legalType
     * @return true if a claim exists with the same combination, false otherwise
     * @see ExistsClaimByMedicineIdAndActionTypeAndLegalTypeQuery
     */
    boolean handle(ExistsClaimByMedicineIdAndActionTypeAndLegalTypeQuery query);
}

