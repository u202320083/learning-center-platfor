package com.casoprofe.casoprofe.reviews.interfaces.rest.resources;

import com.casoprofe.casoprofe.reviews.domain.model.valueobjects.ReviewType;

import java.util.Date;

/**
 * Review resource.
 * @summary
 * This resource represents a review record in the REST API response.
 * Note: This resource does not include audit attributes (createdAt, updatedAt) as per requirements.
 * @since 1.0
 */
public record ReviewResource(
    Long reviewId,
    String medicineId,
    ReviewType reviewType,
    Date publishedAt
) {
}

