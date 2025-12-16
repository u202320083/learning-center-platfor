package com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.emergency.domain.services;

import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.emergency.domain.model.aggregates.EvacuationOrder;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.emergency.domain.model.queries.GetAllEvacuationOrdersQuery;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.emergency.domain.model.queries.GetEvacuationOrderByIdQuery;

import java.util.List;
import java.util.Optional;

/**
 * EvacuationOrderQueryService
 * Service that handles evacuation order queries
 */
public interface EvacuationOrderQueryService {
    /**
     * Handle a get evacuation order by id query
     * @param query The get evacuation order by id query containing the evacuation order id
     * @return The evacuation order
     * @see GetEvacuationOrderByIdQuery
     */
    Optional<EvacuationOrder> handle(GetEvacuationOrderByIdQuery query);
    /**
     * Handle a get all evacuation orders query
     * @param query The get all evacuation orders query
     * @return The list of evacuation orders
     * @see GetAllEvacuationOrdersQuery
     */
    List<EvacuationOrder> handle(GetAllEvacuationOrdersQuery query);
}

