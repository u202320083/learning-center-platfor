package com.examen1.monitoring.interfaces.rest;

import com.examen1.monitoring.domain.model.queries.GetAllMaintenanceTasksQuery;
import com.examen1.monitoring.domain.services.MaintenanceTaskQueryService;
import com.examen1.monitoring.interfaces.rest.resources.MaintenanceTaskResource;
import com.examen1.monitoring.interfaces.rest.transform.MaintenanceTaskResourceFromEntityAssembler;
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
 * Maintenance Tasks Controller
 * <p>
 * REST controller for maintenance tasks endpoints.
 * </p>
 *
 * @author [Your Name]
 */
@RestController
@RequestMapping(value = "/api/v1/maintenance-tasks", produces = APPLICATION_JSON_VALUE)
@Tag(name = "Maintenance Tasks", description = "Available Maintenance Task Endpoints")
public class MaintenanceTasksController {
    private final MaintenanceTaskQueryService maintenanceTaskQueryService;

    /**
     * Constructor
     *
     * @param maintenanceTaskQueryService the MaintenanceTaskQueryService instance
     */
    public MaintenanceTasksController(MaintenanceTaskQueryService maintenanceTaskQueryService) {
        this.maintenanceTaskQueryService = maintenanceTaskQueryService;
    }

    /**
     * Get all maintenance tasks
     * <p>
     * Retrieves all maintenance tasks stored in the system.
     * </p>
     *
     * @return the list of MaintenanceTaskResource resources for all maintenance tasks
     */
    @GetMapping
    @Operation(summary = "Get all maintenance tasks", description = "Get all maintenance tasks")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Maintenance tasks retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "No maintenance tasks found")})
    public ResponseEntity<List<MaintenanceTaskResource>> getAllMaintenanceTasks() {
        var maintenanceTasks = maintenanceTaskQueryService.handle(new GetAllMaintenanceTasksQuery());
        
        if (maintenanceTasks.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        
        var maintenanceTaskResources = maintenanceTasks.stream()
                .map(MaintenanceTaskResourceFromEntityAssembler::toResourceFromEntity)
                .toList();
        
        return ResponseEntity.ok(maintenanceTaskResources);
    }
}

