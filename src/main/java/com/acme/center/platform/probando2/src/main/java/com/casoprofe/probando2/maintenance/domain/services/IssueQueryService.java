package com.casoprofe.probando2.maintenance.domain.services;

import com.casoprofe.probando2.maintenance.domain.model.aggregates.Issue;
import com.casoprofe.probando2.maintenance.domain.model.queries.GetAllIssuesQuery;

import java.util.List;

/**
 * Issue Query Service Interface
 * <p>
 * Service interface for querying issues.
 * </p>
 *
 * @author Carlos Flores
 */
public interface IssueQueryService {

    /**
     * Handles the get all issues query
     *
     * @param query the query
     * @return a list of all issues
     */
    List<Issue> handle(GetAllIssuesQuery query);
}

