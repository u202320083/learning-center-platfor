package com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.emergency.application.acl;

import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.emergency.domain.model.commands.CreateEvacuationOrderCommand;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.emergency.domain.model.valueobjects.EvacuationOrderPriority;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.emergency.domain.services.EvacuationOrderCommandService;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.emergency.interfaces.acl.EmergencyContextFacade;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.shared.domain.model.valueobjects.AssetCode;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EmergencyContextFacadeImpl implements EmergencyContextFacade {
    private final EvacuationOrderCommandService evacuationOrderCommandService;

    public EmergencyContextFacadeImpl(EvacuationOrderCommandService evacuationOrderCommandService) {
        this.evacuationOrderCommandService = evacuationOrderCommandService;
    }

    @Override
    public Long createEvacuationOrder(
            AssetCode assetCode,
            List<String> affectedZones,
            String reason,
            String priority,
            LocalDateTime issuedAt,
            LocalDateTime validUntil
    ) {
        var evacuationOrderPriority = EvacuationOrderPriority.valueOf(priority);
        var createEvacuationOrderCommand = new CreateEvacuationOrderCommand(
                assetCode,
                affectedZones,
                reason,
                evacuationOrderPriority,
                issuedAt,
                validUntil
        );
        var evacuationOrder = evacuationOrderCommandService.handle(createEvacuationOrderCommand);
        return evacuationOrder.isEmpty() ? Long.valueOf(0L) : evacuationOrder.get().getId();
    }
}

