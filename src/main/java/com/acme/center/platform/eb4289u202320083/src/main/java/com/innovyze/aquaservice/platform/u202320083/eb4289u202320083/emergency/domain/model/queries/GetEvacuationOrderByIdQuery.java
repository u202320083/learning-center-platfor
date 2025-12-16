package com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.emergency.domain.model.queries;

/**
 * Query to get evacuation order by id.
 * @param evacuationOrderId Evacuation order id.
 */
public record GetEvacuationOrderByIdQuery(Long evacuationOrderId) {
    /**
     * Constructor.
     * @param evacuationOrderId Evacuation order id.
     *                          Must be greater than 0.
     *                          Must not be null.
     * @throws IllegalArgumentException If the evacuation order ID is invalid.
     */
    public GetEvacuationOrderByIdQuery {
        if (evacuationOrderId == null || evacuationOrderId <= 0) throw new IllegalArgumentException("Evacuation order id is required.");
    }
}

