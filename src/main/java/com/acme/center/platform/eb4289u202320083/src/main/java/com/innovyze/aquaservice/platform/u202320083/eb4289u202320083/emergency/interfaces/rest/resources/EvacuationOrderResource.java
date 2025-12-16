package com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.emergency.interfaces.rest.resources;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Evacuation order resource.
 */
public record EvacuationOrderResource(
        Long id,
        String assetCode,
        List<String> affectedZones,
        String reason,
        String priority,
        LocalDateTime issuedAt,
        String state,
        LocalDateTime validUntil,
        java.util.Date createdAt,
        java.util.Date updatedAt
) {
}

