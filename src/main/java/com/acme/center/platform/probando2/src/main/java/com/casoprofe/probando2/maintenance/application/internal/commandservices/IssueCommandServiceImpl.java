package com.casoprofe.probando2.maintenance.application.internal.commandservices;

import com.casoprofe.probando2.maintenance.domain.model.aggregates.Issue;
import com.casoprofe.probando2.maintenance.domain.model.commands.CreateIssueCommand;
import com.casoprofe.probando2.maintenance.domain.services.IssueCommandService;
import com.casoprofe.probando2.maintenance.infrastructure.persistence.jpa.repositories.IssueRepository;
import org.springframework.stereotype.Service;

/**
 * Issue Command Service Implementation
 * <p>
 * Implementation of {@link IssueCommandService} to handle issue commands.
 * </p>
 *
 * @author Carlos Flores
 */
@Service
public class IssueCommandServiceImpl implements IssueCommandService {

    private final IssueRepository issueRepository;

    /**
     * Constructor
     *
     * @param issueRepository the issue repository
     */
    public IssueCommandServiceImpl(IssueRepository issueRepository) {
        this.issueRepository = issueRepository;
    }

    /**
     * Handles the create issue command
     *
     * @param command the create issue command
     * @return the ID of the created issue
     */
    @Override
    public Long handle(CreateIssueCommand command) {
        var issue = new Issue(command);
        try {
            issueRepository.save(issue);
            return issue.getId();
        } catch (Exception e) {
            throw new IllegalArgumentException("Error saving issue: %s".formatted(e.getMessage()));
        }
    }
}

