package com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.interfaces.rest;

import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.domain.services.FailureReportCommandService;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.interfaces.rest.resources.CreateFailureReportResource;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.interfaces.rest.resources.FailureReportResource;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.interfaces.rest.transform.CreateFailureReportCommandFromResourceAssembler;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.interfaces.rest.transform.FailureReportResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

/**
 * Failure Reports Controller
 */
@RestController
@RequestMapping(value = "/api/v1/failure-reports", produces = APPLICATION_JSON_VALUE)
@Tag(name = "Failure Reports", description = "Available Failure Report Endpoints")
public class FailureReportsController {
    private final FailureReportCommandService failureReportCommandService;

    /**
     * Constructor
     *
     * @param failureReportCommandService Failure Report Command Service
     */
    public FailureReportsController(FailureReportCommandService failureReportCommandService) {
        this.failureReportCommandService = failureReportCommandService;
    }

    /**
     * Create Failure Report
     * <p>
     * Creates a new failure report. The system will automatically evaluate the failure report
     * against risk parameters and set the appropriate state (FLAGGED or ACCEPTED).
     * If the impact exceeds the severity threshold, an evacuation order may be created.
     * </p>
     *
     * @param resource The {@link CreateFailureReportResource} object containing the failure report data
     * @return The {@link FailureReportResource} Resource of the created failure report with status 201 (Created)
     */
    @PostMapping(consumes = APPLICATION_JSON_VALUE)
    @Operation(summary = "Create Failure Report", description = "Create a new failure report for infrastructure incidents")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Failure report created successfully"),
            @ApiResponse(responseCode = "400", description = "Bad request - Invalid input data or validation failed"),
            @ApiResponse(responseCode = "409", description = "Conflict - Duplicate failure report exists for the same asset code and failure type on the same day")
    })
    public ResponseEntity<FailureReportResource> createFailureReport(@RequestBody CreateFailureReportResource resource) {
        var createFailureReportCommand = CreateFailureReportCommandFromResourceAssembler.toCommandFromResource(resource);
        var failureReportOptional = failureReportCommandService.handle(createFailureReportCommand);
        
        if (failureReportOptional.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        
        var createdFailureReport = failureReportOptional.get();
        var failureReportResource = FailureReportResourceFromEntityAssembler.toResourceFromEntity(createdFailureReport);
        return new ResponseEntity<>(failureReportResource, HttpStatus.CREATED);
    }
}

