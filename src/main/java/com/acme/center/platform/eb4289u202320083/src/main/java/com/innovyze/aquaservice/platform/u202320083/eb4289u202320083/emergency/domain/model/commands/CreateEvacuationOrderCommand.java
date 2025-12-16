package com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.emergency.domain.model.commands;

import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.emergency.domain.model.valueobjects.EvacuationOrderPriority;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.shared.domain.model.valueobjects.AssetCode;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Command to create an evacuation order
 * @param assetCode the asset code.
 *                  Cannot be null
 * @param affectedZones the affected zones.
 *                      Cannot be null or empty
 * @param reason the reason for the evacuation order.
 *               Cannot be null or blank
 * @param priority the priority of the evacuation order.
 *                 Cannot be null
 * @param issuedAt the date and time when the evacuation order was issued.
 *                 Cannot be null
 * @param validUntil the date and time until which the evacuation order is valid.
 *                   Cannot be null and must be at least 24 hours after issuedAt
 */
public record CreateEvacuationOrderCommand(
        AssetCode assetCode,
        List<String> affectedZones,
        String reason,
        EvacuationOrderPriority priority,
        LocalDateTime issuedAt,
        LocalDateTime validUntil
) {
    /**
     * Constructor
     * @param assetCode the asset code.
     *                  Cannot be null
     * @param affectedZones the affected zones.
     *                      Cannot be null or empty
     * @param reason the reason for the evacuation order.
     *               Cannot be null or blank
     * @param priority the priority of the evacuation order.
     *                 Cannot be null
     * @param issuedAt the date and time when the evacuation order was issued.
     *                 Cannot be null
     * @param validUntil the date and time until which the evacuation order is valid.
     *                   Cannot be null and must be at least 24 hours after issuedAt
     * @throws IllegalArgumentException if assetCode is null
     * @throws IllegalArgumentException if affectedZones is null or empty
     * @throws IllegalArgumentException if reason is null or blank
     * @throws IllegalArgumentException if priority is null
     * @throws IllegalArgumentException if issuedAt is null
     * @throws IllegalArgumentException if validUntil is null
     * @throws IllegalArgumentException if issuedAt is greater than current date and time
     * @throws IllegalArgumentException if validUntil is not at least 24 hours after issuedAt
     */
    public CreateEvacuationOrderCommand {
        if (assetCode == null) {
            throw new IllegalArgumentException("assetCode cannot be null");
        }
        if (affectedZones == null || affectedZones.isEmpty()) {
            throw new IllegalArgumentException("affectedZones cannot be null or empty");
        }
        if (reason == null || reason.isBlank()) {
            throw new IllegalArgumentException("reason cannot be null or blank");
        }
        if (priority == null) {
            throw new IllegalArgumentException("priority cannot be null");
        }
        if (issuedAt == null) {
            throw new IllegalArgumentException("issuedAt cannot be null");
        }
        if (validUntil == null) {
            throw new IllegalArgumentException("validUntil cannot be null");
        }
        LocalDateTime now = LocalDateTime.now();
        if (issuedAt.isAfter(now)) {
            throw new IllegalArgumentException("issuedAt cannot be greater than current date and time");
        }
        LocalDateTime minValidUntil = issuedAt.plusHours(24);
        if (validUntil.isBefore(minValidUntil)) {
            throw new IllegalArgumentException("validUntil must be at least 24 hours after issuedAt");
        }
    }
}

