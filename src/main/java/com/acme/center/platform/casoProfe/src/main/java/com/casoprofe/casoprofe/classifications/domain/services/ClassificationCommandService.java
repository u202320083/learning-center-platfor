package com.casoprofe.casoprofe.classifications.domain.services;

import com.casoprofe.casoprofe.classifications.domain.model.commands.SeedClassificationsCommand;

/**
 * ClassificationCommandService
 * Service that handles classification commands
 * @summary
 * This service interface defines the contract for handling classification-related commands.
 * It follows the CQRS pattern by separating command operations from query operations.
 * @since 1.0
 */
public interface ClassificationCommandService {
    /**
     * Handle a seed classifications command
     * @param command The seed classifications command
     * @see SeedClassificationsCommand
     */
    void handle(SeedClassificationsCommand command);
}

