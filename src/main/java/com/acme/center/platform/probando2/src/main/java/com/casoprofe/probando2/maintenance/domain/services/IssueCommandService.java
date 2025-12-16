package com.casoprofe.probando2.maintenance.domain.services;

import com.casoprofe.probando2.maintenance.domain.model.commands.CreateIssueCommand;

/**
 * Issue Command Service Interface
 * <p>
 * Service interface for handling issue commands.
 * </p>
 *
 * @author Carlos Flores
 */
public interface IssueCommandService {

    /**
     * Handles the create issue command
     *
     * @param command the create issue command
     * @return the ID of the created issue
     */
    Long handle(CreateIssueCommand command);
}

