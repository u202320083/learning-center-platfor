package com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.emergency.domain.services;

import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.emergency.domain.model.aggregates.EvacuationOrder;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.emergency.domain.model.commands.CreateEvacuationOrderCommand;

import java.util.Optional;

/**
 * EvacuationOrderCommandService
 * Service that handles evacuation order commands
 */
public interface EvacuationOrderCommandService {
    /**
     * Handle a create evacuation order command
     * @param command The create evacuation order command containing the evacuation order data
     * @return The created evacuation order
     * @see CreateEvacuationOrderCommand
     */
    Optional<EvacuationOrder> handle(CreateEvacuationOrderCommand command);
}

