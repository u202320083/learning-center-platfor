package com.casoprofe.probando2.maintenance.interfaces.rest;

import com.casoprofe.probando2.maintenance.domain.model.queries.GetAllIssuesQuery;
import com.casoprofe.probando2.maintenance.domain.services.IssueQueryService;
import com.casoprofe.probando2.maintenance.interfaces.rest.resources.IssueResource;
import com.casoprofe.probando2.maintenance.interfaces.rest.transform.IssueResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

/**
 * Issues Controller
 * <p>
 * REST controller for issues endpoints.
 * </p>
 *
 * @author Carlos Flores
 */
@RestController
@RequestMapping(value = "/api/v1/issues", produces = APPLICATION_JSON_VALUE)
@Tag(name = "Issues", description = "Available Issue Endpoints")
public class IssuesController {

    private final IssueQueryService issueQueryService;

    /**
     * Constructor
     *
     * @param issueQueryService the IssueQueryService instance
     */
    public IssuesController(IssueQueryService issueQueryService) {
        this.issueQueryService = issueQueryService;
    }

    /**
     * Get all issues
     * <p>
     * Retrieves all issues stored in the system.
     * </p>
     *
     * @return the list of IssueResource resources for all issues
     */
    @GetMapping
    @Operation(summary = "Get all issues", description = "Get all issues")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Issues retrieved successfully")})
    public ResponseEntity<List<IssueResource>> getAllIssues() {
        var issues = issueQueryService.handle(new GetAllIssuesQuery());

        var issueResources = issues.stream()
                .map(IssueResourceFromEntityAssembler::toResourceFromEntity)
                .toList();

        return ResponseEntity.ok(issueResources);
    }
}

