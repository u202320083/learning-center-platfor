package com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.emergency.interfaces.rest;

import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.emergency.domain.model.queries.GetAllEvacuationOrdersQuery;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.emergency.domain.services.EvacuationOrderQueryService;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.emergency.interfaces.rest.resources.EvacuationOrderResource;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.emergency.interfaces.rest.transform.EvacuationOrderResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

/**
 * Evacuation Orders Controller
 */
@RestController
@RequestMapping(value = "/api/v1/evacuation-orders", produces = APPLICATION_JSON_VALUE)
@Tag(name = "Evacuation Orders", description = "Available Evacuation Order Endpoints")
public class EvacuationOrdersController {
    private final EvacuationOrderQueryService evacuationOrderQueryService;

    /**
     * Constructor
     *
     * @param evacuationOrderQueryService Evacuation Order Query Service
     */
    public EvacuationOrdersController(EvacuationOrderQueryService evacuationOrderQueryService) {
        this.evacuationOrderQueryService = evacuationOrderQueryService;
    }

    /**
     * Get all evacuation orders
     * <p>
     * Retrieves all evacuation orders stored in the system.
     * The response includes audit attributes (createdAt, updatedAt) as specified in the exam requirements.
     * </p>
     *
     * @return The list of {@link EvacuationOrderResource} resources for all evacuation orders
     */
    @GetMapping
    @Operation(summary = "Get all evacuation orders", description = "Retrieve all evacuation orders from the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Evacuation orders retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "No evacuation orders found")
    })
    public ResponseEntity<List<EvacuationOrderResource>> getAllEvacuationOrders() {
        var evacuationOrders = evacuationOrderQueryService.handle(new GetAllEvacuationOrdersQuery());
        if (evacuationOrders.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        var evacuationOrderResources = evacuationOrders.stream()
                .map(EvacuationOrderResourceFromEntityAssembler::toResourceFromEntity)
                .toList();
        return ResponseEntity.ok(evacuationOrderResources);
    }
}

