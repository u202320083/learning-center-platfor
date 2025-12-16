package com.examen1.inspections.interfaces.rest;

import com.examen1.inspections.domain.services.InspectionRecordCommandService;
import com.examen1.inspections.domain.services.InspectionRecordQueryService;
import com.examen1.inspections.interfaces.rest.resources.CreateInspectionRecordResource;
import com.examen1.inspections.interfaces.rest.resources.InspectionRecordResource;
import com.examen1.inspections.interfaces.rest.transform.CreateInspectionRecordCommandFromResourceAssembler;
import com.examen1.inspections.interfaces.rest.transform.InspectionRecordResourceFromEntityAssembler;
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
 * Inspection Records Controller
 * <p>
 * REST controller for inspection records endpoints.
 * </p>
 *
 * @author [Your Name]
 */
@RestController
@RequestMapping(value = "/api/v1/inspection-records", produces = APPLICATION_JSON_VALUE)
@Tag(name = "Inspection Records", description = "Available Inspection Record Endpoints")
public class InspectionRecordsController {
    private final InspectionRecordCommandService inspectionRecordCommandService;
    private final InspectionRecordQueryService inspectionRecordQueryService;

    /**
     * Constructor
     *
     * @param inspectionRecordCommandService the InspectionRecordCommandService instance
     * @param inspectionRecordQueryService   the InspectionRecordQueryService instance
     */
    public InspectionRecordsController(
            InspectionRecordCommandService inspectionRecordCommandService,
            InspectionRecordQueryService inspectionRecordQueryService) {
        this.inspectionRecordCommandService = inspectionRecordCommandService;
        this.inspectionRecordQueryService = inspectionRecordQueryService;
    }

    /**
     * Create a new inspection record
     * <p>
     * Creates a new inspection record with the provided data. The inspection record is evaluated
     * against safety standards, and if the measured value is outside the acceptable range,
     * a MaintenanceTaskRequiredEvent is emitted.
     * </p>
     *
     * @param resource the CreateInspectionRecordResource instance
     * @return the InspectionRecordResource resource for the created inspection record with status 201
     */
    @PostMapping
    @Operation(summary = "Create a new inspection record", description = "Create a new inspection record")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Inspection record created"),
            @ApiResponse(responseCode = "400", description = "Invalid input"),
            @ApiResponse(responseCode = "404", description = "Safety standard not found")})
    public ResponseEntity<InspectionRecordResource> createInspectionRecord(
            @RequestBody CreateInspectionRecordResource resource) {
        var createCommand = CreateInspectionRecordCommandFromResourceAssembler.toCommandFromResource(resource);
        var inspectionRecord = inspectionRecordCommandService.handle(createCommand);
        
        if (inspectionRecord.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        
        var inspectionRecordResource = InspectionRecordResourceFromEntityAssembler.toResourceFromEntity(inspectionRecord.get());
        return new ResponseEntity<>(inspectionRecordResource, HttpStatus.CREATED);
    }
}

