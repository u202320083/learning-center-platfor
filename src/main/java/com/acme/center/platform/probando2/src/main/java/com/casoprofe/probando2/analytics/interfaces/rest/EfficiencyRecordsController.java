package com.casoprofe.probando2.analytics.interfaces.rest;

import com.casoprofe.probando2.analytics.domain.services.EfficiencyRecordCommandService;
import com.casoprofe.probando2.analytics.interfaces.rest.resources.CreateEfficiencyRecordResource;
import com.casoprofe.probando2.analytics.interfaces.rest.resources.EfficiencyRecordResource;
import com.casoprofe.probando2.analytics.interfaces.rest.transform.CreateEfficiencyRecordCommandFromResourceAssembler;
import com.casoprofe.probando2.analytics.interfaces.rest.transform.EfficiencyRecordResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

/**
 * Efficiency Records Controller
 * <p>
 * REST controller for efficiency records endpoints.
 * </p>
 *
 * @author Carlos Flores
 */
@RestController
@RequestMapping(value = "/api/v1/efficiency-records", produces = APPLICATION_JSON_VALUE)
@Tag(name = "Efficiency Records", description = "Available Efficiency Record Endpoints")
public class EfficiencyRecordsController {

    private final EfficiencyRecordCommandService efficiencyRecordCommandService;

    /**
     * Constructor
     *
     * @param efficiencyRecordCommandService the EfficiencyRecordCommandService instance
     */
    public EfficiencyRecordsController(EfficiencyRecordCommandService efficiencyRecordCommandService) {
        this.efficiencyRecordCommandService = efficiencyRecordCommandService;
    }

    /**
     * Create a new efficiency record
     * <p>
     * Creates a new efficiency record with the provided data. The record is evaluated
     * against thresholds, and if the averageKmPerGallon is outside the acceptable range,
     * an EfficiencyBeyondThresholdEvent is emitted which creates an issue.
     * </p>
     *
     * @param resource the CreateEfficiencyRecordResource instance
     * @return the EfficiencyRecordResource for the created efficiency record with status 201
     */
    @PostMapping
    @Operation(summary = "Create a new efficiency record", description = "Create a new efficiency record")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Efficiency record created"),
            @ApiResponse(responseCode = "400", description = "Invalid input"),
            @ApiResponse(responseCode = "404", description = "Threshold not found")})
    public ResponseEntity<EfficiencyRecordResource> createEfficiencyRecord(
            @RequestBody CreateEfficiencyRecordResource resource) {
        var createCommand = CreateEfficiencyRecordCommandFromResourceAssembler.toCommandFromResource(resource);
        var efficiencyRecord = efficiencyRecordCommandService.handle(createCommand);

        if (efficiencyRecord.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        var efficiencyRecordResource = EfficiencyRecordResourceFromEntityAssembler.toResourceFromEntity(efficiencyRecord.get());
        return new ResponseEntity<>(efficiencyRecordResource, HttpStatus.CREATED);
    }
}

