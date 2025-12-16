package com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.emergency.application.internal.commandservices;

import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.emergency.domain.model.aggregates.EvacuationOrder;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.emergency.domain.model.commands.CreateEvacuationOrderCommand;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.emergency.domain.services.EvacuationOrderCommandService;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.emergency.infrastructure.persistence.jpa.repositories.EvacuationOrderRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Implementation of the EvacuationOrderCommandService interface.
 * <p>This class is responsible for handling the commands related to the EvacuationOrder aggregate. It requires an EvacuationOrderRepository.</p>
 * @see EvacuationOrderCommandService
 * @see EvacuationOrderRepository
 */
@Service
public class EvacuationOrderCommandServiceImpl implements EvacuationOrderCommandService {
    private final EvacuationOrderRepository evacuationOrderRepository;

    /**
     * Constructor of the class.
     * @param evacuationOrderRepository the repository to be used by the class.
     */
    public EvacuationOrderCommandServiceImpl(EvacuationOrderRepository evacuationOrderRepository) {
        this.evacuationOrderRepository = evacuationOrderRepository;
    }

    // inherit javadoc
    @Override
    public Optional<EvacuationOrder> handle(CreateEvacuationOrderCommand command) {
        var evacuationOrder = new EvacuationOrder(command);
        try {
            var savedEvacuationOrder = evacuationOrderRepository.save(evacuationOrder);
            return Optional.of(savedEvacuationOrder);
        } catch (Exception e) {
            throw new IllegalArgumentException("Error saving evacuation order: %s".formatted(e.getMessage()));
        }
    }
}

