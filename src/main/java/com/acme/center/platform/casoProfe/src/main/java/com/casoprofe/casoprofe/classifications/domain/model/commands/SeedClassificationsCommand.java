package com.casoprofe.casoprofe.classifications.domain.model.commands;

/**
 * Command to seed classifications into the database
 * @summary
 * This command is used to populate the database with the initial classification data
 * when the application starts (ApplicationReady event).
 * The classifications are predefined and include various action types and legal types.
 * @since 1.0
 */
public record SeedClassificationsCommand() {
    // This command doesn't need parameters as the classifications are predefined
}

