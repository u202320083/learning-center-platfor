package com.casoprofe.casoprofe.claims.application.internal.commandservices;

import com.casoprofe.casoprofe.claims.application.internal.outboundservices.acl.ExternalClassificationService;
import com.casoprofe.casoprofe.claims.domain.exceptions.DuplicateClaimException;
import com.casoprofe.casoprofe.claims.domain.model.aggregates.Claim;
import com.casoprofe.casoprofe.claims.domain.model.commands.CreateClaimCommand;
import com.casoprofe.casoprofe.claims.domain.model.queries.ExistsClaimByMedicineIdAndActionTypeAndLegalTypeQuery;
import com.casoprofe.casoprofe.claims.domain.services.ClaimCommandService;
import com.casoprofe.casoprofe.claims.domain.services.ClaimQueryService;
import com.casoprofe.casoprofe.claims.infrastructure.persistence.jpa.repositories.ClaimRepository;
import com.casoprofe.casoprofe.shared.domain.model.valueobjects.MedicineId;
import org.springframework.stereotype.Service;

/**
 * Implementation of the ClaimCommandService interface.
 * <p>This class is responsible for handling the commands related to the Claim aggregate. It requires a ClaimRepository.</p>
 * @see ClaimCommandService
 * @see ClaimRepository
 * @since 1.0
 */
@Service
public class ClaimCommandServiceImpl implements ClaimCommandService {
    private final ClaimRepository claimRepository;
    private final ClaimQueryService claimQueryService;
    private final ExternalClassificationService externalClassificationService;

    /**
     * Constructor of the class.
     * @param claimRepository the repository to be used by the class.
     * @param claimQueryService the query service to validate duplicates.
     * @param externalClassificationService the external service to validate classifications.
     */
    public ClaimCommandServiceImpl(
            ClaimRepository claimRepository,
            ClaimQueryService claimQueryService,
            ExternalClassificationService externalClassificationService) {
        this.claimRepository = claimRepository;
        this.claimQueryService = claimQueryService;
        this.externalClassificationService = externalClassificationService;
    }

    // inherit javadoc
    @Override
    public Long handle(CreateClaimCommand command) {
        // Validate that the combination of actionType and legalType exists in Classifications
        if (!externalClassificationService.existsByActionTypeAndLegalType(command.actionType(), command.legalType())) {
            throw new IllegalArgumentException(
                "Classification with actionType '%s' and legalType '%s' does not exist."
                    .formatted(command.actionType(), command.legalType())
            );
        }

        // Convert String medicineId to MedicineId value object
        var medicineId = new MedicineId(command.medicineId());

        // Validate that no duplicate claim exists
        var existsQuery = new ExistsClaimByMedicineIdAndActionTypeAndLegalTypeQuery(
            command.medicineId(),
            command.actionType(),
            command.legalType()
        );
        if (claimQueryService.handle(existsQuery)) {
            throw new DuplicateClaimException(command.medicineId(), command.actionType(), command.legalType());
        }

        // Create the claim
        var claim = new Claim(medicineId, command.actionType(), command.legalType(), command.comments(), command.registeredAt());
        
        try {
            claimRepository.save(claim);
            // Domain events are automatically published by Spring Data when the aggregate extends AbstractAggregateRoot
            return claim.getId();
        } catch (Exception e) {
            throw new IllegalArgumentException("Error saving claim: %s".formatted(e.getMessage()));
        }
    }
}

