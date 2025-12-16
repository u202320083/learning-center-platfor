package com.casoprofe.casoprofe.reviews.interfaces.rest;

import com.casoprofe.casoprofe.reviews.domain.model.queries.GetAllReviewsQuery;
import com.casoprofe.casoprofe.reviews.domain.services.ReviewQueryService;
import com.casoprofe.casoprofe.reviews.interfaces.rest.resources.ReviewResource;
import com.casoprofe.casoprofe.reviews.interfaces.rest.transform.ReviewResourceFromEntityAssembler;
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
 * ReviewsController
 * <p>
 *     All review related endpoints.
 * </p>
 * @since 1.0
 */
@RestController
@RequestMapping(value = "/api/v1/reviews", produces = APPLICATION_JSON_VALUE)
@Tag(name = "Reviews", description = "Available Review Endpoints")
public class ReviewsController {
    private final ReviewQueryService reviewQueryService;

    /**
     * Constructor
     *
     * @param reviewQueryService The {@link ReviewQueryService} instance
     */
    public ReviewsController(ReviewQueryService reviewQueryService) {
        this.reviewQueryService = reviewQueryService;
    }

    /**
     * Get all reviews
     *
     * @return The list of {@link ReviewResource} resources for all reviews
     */
    @GetMapping
    @Operation(summary = "Get all reviews", description = "Get all reviews")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Reviews found"),
            @ApiResponse(responseCode = "404", description = "Reviews not found")})
    public ResponseEntity<List<ReviewResource>> getAllReviews() {
        var getAllReviewsQuery = new GetAllReviewsQuery();
        var reviews = reviewQueryService.handle(getAllReviewsQuery);
        if (reviews.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        var reviewResources = reviews.stream()
                .map(ReviewResourceFromEntityAssembler::toResourceFromEntity)
                .toList();
        return ResponseEntity.ok(reviewResources);
    }
}

