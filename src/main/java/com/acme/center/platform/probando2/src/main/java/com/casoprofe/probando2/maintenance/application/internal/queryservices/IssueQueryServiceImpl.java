package com.casoprofe.probando2.maintenance.application.internal.queryservices;

import com.casoprofe.probando2.maintenance.domain.model.aggregates.Issue;
import com.casoprofe.probando2.maintenance.domain.model.queries.GetAllIssuesQuery;
import com.casoprofe.probando2.maintenance.domain.services.IssueQueryService;
import com.casoprofe.probando2.maintenance.infrastructure.persistence.jpa.repositories.IssueRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Issue Query Service Implementation
 * <p>
 * Implementation of {@link IssueQueryService} to handle issue queries.
 * </p>
 *
 * @author Carlos Flores
 */
@Service
public class IssueQueryServiceImpl implements IssueQueryService {

    private final IssueRepository issueRepository;

    /**
     * Constructor
     *
     * @param issueRepository the issue repository
     */
    public IssueQueryServiceImpl(IssueRepository issueRepository) {
        this.issueRepository = issueRepository;
    }

    /**
     * Handles the get all issues query
     *
     * @param query the query
     * @return a list of all issues
     */
    @Override
    public List<Issue> handle(GetAllIssuesQuery query) {
        return issueRepository.findAll();
    }
}

