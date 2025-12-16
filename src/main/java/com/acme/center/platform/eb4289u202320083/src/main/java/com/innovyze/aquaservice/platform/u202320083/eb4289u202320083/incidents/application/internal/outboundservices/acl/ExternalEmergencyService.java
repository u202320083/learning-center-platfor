package com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.application.internal.outboundservices.acl;

import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.emergency.interfaces.acl.EmergencyContextFacade;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.shared.domain.model.valueobjects.AssetCode;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * External Emergency Service
 */
@Service
public class ExternalEmergencyService {
    private final EmergencyContextFacade emergencyContextFacade;

    /**
     * Constructor
     *
     * @param emergencyContextFacade Emergency Context Facade
     */
    public ExternalEmergencyService(EmergencyContextFacade emergencyContextFacade) {
        this.emergencyContextFacade = emergencyContextFacade;
    }

    /**
     * Create Evacuation Order
     * @param assetCode the asset code
     * @param affectedZones the affected zones
     * @param reason the reason for the evacuation order
     * @param priority the priority of the evacuation order
     * @param issuedAt the date and time when the evacuation order was issued
     * @param validUntil the date and time until which the evacuation order is valid
     * @return The evacuation order ID
     */
    public Long createEvacuationOrder(
            AssetCode assetCode,
            List<String> affectedZones,
            String reason,
            String priority,
            LocalDateTime issuedAt,
            LocalDateTime validUntil
    ) {
        return emergencyContextFacade.createEvacuationOrder(assetCode, affectedZones, reason, priority, issuedAt, validUntil);
    }
}

