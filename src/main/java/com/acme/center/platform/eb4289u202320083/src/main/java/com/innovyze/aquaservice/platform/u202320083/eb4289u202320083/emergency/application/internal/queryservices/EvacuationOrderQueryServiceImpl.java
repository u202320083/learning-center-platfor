package com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.emergency.application.internal.queryservices;

import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.emergency.domain.model.aggregates.EvacuationOrder;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.emergency.domain.model.queries.GetAllEvacuationOrdersQuery;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.emergency.domain.model.queries.GetEvacuationOrderByIdQuery;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.emergency.domain.services.EvacuationOrderQueryService;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.emergency.infrastructure.persistence.jpa.repositories.EvacuationOrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Implementation of the EvacuationOrderQueryService interface.
 */
@Service
public class EvacuationOrderQueryServiceImpl implements EvacuationOrderQueryService {
    private final EvacuationOrderRepository evacuationOrderRepository;

    /**
     * Constructor.
     *
     * @param evacuationOrderRepository the evacuation order repository
     * @see EvacuationOrderRepository
     */
    public EvacuationOrderQueryServiceImpl(EvacuationOrderRepository evacuationOrderRepository) {
        this.evacuationOrderRepository = evacuationOrderRepository;
    }

    // inherited javadoc
    @Override
    public Optional<EvacuationOrder> handle(GetEvacuationOrderByIdQuery query) {
        return evacuationOrderRepository.findById(query.evacuationOrderId());
    }

    // inherited javadoc
    @Override
    public List<EvacuationOrder> handle(GetAllEvacuationOrdersQuery query) {
        return evacuationOrderRepository.findAll();
    }
}

