package com.casoprofe.casoprofe.claims.interfaces.rest;

import com.casoprofe.casoprofe.claims.domain.model.queries.GetClaimByIdQuery;
import com.casoprofe.casoprofe.claims.domain.services.ClaimCommandService;
import com.casoprofe.casoprofe.claims.domain.services.ClaimQueryService;
import com.casoprofe.casoprofe.claims.interfaces.rest.resources.ClaimResource;
import com.casoprofe.casoprofe.claims.interfaces.rest.resources.CreateClaimResource;
import com.casoprofe.casoprofe.claims.interfaces.rest.transform.ClaimResourceFromEntityAssembler;
import com.casoprofe.casoprofe.claims.interfaces.rest.transform.CreateClaimCommandFromResourceAssembler;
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
 * ClaimsController
 * <p>
 *     All claim related endpoints.
 * </p>
 * @since 1.0
 */
@RestController
@RequestMapping(value = "/api/v1/claims", produces = APPLICATION_JSON_VALUE)
@Tag(name = "Claims", description = "Available Claim Endpoints")
public class ClaimsController {
    private final ClaimCommandService claimCommandService;
    private final ClaimQueryService claimQueryService;

    /**
     * Constructor
     *
     * @param claimCommandService The {@link ClaimCommandService} instance
     * @param claimQueryService   The {@link ClaimQueryService} instance
     */
    public ClaimsController(ClaimCommandService claimCommandService, ClaimQueryService claimQueryService) {
        this.claimCommandService = claimCommandService;
        this.claimQueryService = claimQueryService;
    }

    /**
     * Create a new claim record
     *
     * @param resource The {@link CreateClaimResource} instance
     * @return The {@link ClaimResource} resource for the created claim with status 201 (created)
     */
    @PostMapping
    @Operation(summary = "Create a new claim record", description = "Create a new claim record")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Claim created"),
            @ApiResponse(responseCode = "400", description = "Invalid input"),
            @ApiResponse(responseCode = "404", description = "Claim not found")})
    public ResponseEntity<ClaimResource> createClaim(@RequestBody CreateClaimResource resource) {
        var createClaimCommand = CreateClaimCommandFromResourceAssembler.toCommandFromResource(resource);
        var claimId = claimCommandService.handle(createClaimCommand);
        if (claimId == null || claimId == 0L) {
            return ResponseEntity.badRequest().build();
        }
        var getClaimByIdQuery = new GetClaimByIdQuery(claimId);
        var claim = claimQueryService.handle(getClaimByIdQuery);
        if (claim.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        var claimEntity = claim.get();
        var claimResource = ClaimResourceFromEntityAssembler.toResourceFromEntity(claimEntity);
        return new ResponseEntity<>(claimResource, HttpStatus.CREATED);
    }
}

