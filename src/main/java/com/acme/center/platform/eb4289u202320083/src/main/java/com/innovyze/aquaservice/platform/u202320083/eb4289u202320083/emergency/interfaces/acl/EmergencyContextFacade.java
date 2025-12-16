package com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.emergency.interfaces.acl;

import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.shared.domain.model.valueobjects.AssetCode;

import java.time.LocalDateTime;
import java.util.List;

/**
 * EmergencyContextFacade
 */
public interface EmergencyContextFacade {
    /**
     * Create an evacuation order
     * @param assetCode The asset code
     * @param affectedZones The affected zones
     * @param reason The reason for the evacuation order
     * @param priority The priority of the evacuation order
     * @param issuedAt The date and time when the evacuation order was issued
     * @param validUntil The date and time until which the evacuation order is valid
     * @return The evacuation order ID
     */
    Long createEvacuationOrder(
            AssetCode assetCode,
            List<String> affectedZones,
            String reason,
            String priority,
            LocalDateTime issuedAt,
            LocalDateTime validUntil
    );
}

