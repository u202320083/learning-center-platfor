package com.casoprofe.casoprofe.claims.domain.services;

import com.casoprofe.casoprofe.claims.domain.model.commands.CreateClaimCommand;

/**
 * ClaimCommandService
 * Service that handles claim commands
 * @summary
 * This service interface defines the contract for handling claim-related commands.
 * It follows the CQRS pattern by separating command operations from query operations.
 * @since 1.0
 */
public interface ClaimCommandService {
    /**
     * Handle a create claim command
     * @param command The create claim command containing the claim data
     * @return The ID of the created claim
     * @see CreateClaimCommand
     */
    Long handle(CreateClaimCommand command);
}

