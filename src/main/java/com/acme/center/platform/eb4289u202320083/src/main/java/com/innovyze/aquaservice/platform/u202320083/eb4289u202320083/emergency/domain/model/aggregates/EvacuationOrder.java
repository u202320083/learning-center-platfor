package com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.emergency.domain.model.aggregates;

import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.emergency.domain.model.commands.CreateEvacuationOrderCommand;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.emergency.domain.model.valueobjects.EvacuationOrderPriority;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.emergency.domain.model.valueobjects.EvacuationOrderState;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.shared.domain.model.aggregates.AuditableAbstractAggregateRoot;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.shared.domain.model.valueobjects.AssetCode;
import jakarta.persistence.*;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.List;

/**
 * EvacuationOrder aggregate root
 * @summary
 * This aggregate root represents an evacuation order.
 * An evacuation order is issued when a failure report exceeds the severity threshold and requires evacuation of affected zones.
 * @since 1.0
 */
@Getter
@Entity
public class EvacuationOrder extends AuditableAbstractAggregateRoot<EvacuationOrder> {
    @Embedded
    @Column(name = "asset_code", nullable = false)
    private AssetCode assetCode;

    @ElementCollection
    @CollectionTable(name = "evacuation_order_affected_zones", joinColumns = @JoinColumn(name = "evacuation_order_id"))
    @Column(name = "zone")
    private List<String> affectedZones;

    @Column(nullable = false)
    private String reason;

    @Enumerated(EnumType.ORDINAL)
    @Column(nullable = false)
    private EvacuationOrderPriority priority;

    @Column(nullable = false)
    private LocalDateTime issuedAt;

    @Enumerated(EnumType.ORDINAL)
    @Column(nullable = false)
    private EvacuationOrderState state;

    @Column(nullable = false)
    private LocalDateTime validUntil;

    /**
     * Create a new evacuation order
     */
    public EvacuationOrder() {
    }

    /**
     * Create a new evacuation order with information from the command
     * @param command The command to create the evacuation order
     * @see CreateEvacuationOrderCommand
     */
    public EvacuationOrder(CreateEvacuationOrderCommand command) {
        this.assetCode = command.assetCode();
        this.affectedZones = command.affectedZones();
        this.reason = command.reason();
        this.priority = command.priority();
        this.issuedAt = command.issuedAt();
        this.state = EvacuationOrderState.ISSUED;
        this.validUntil = command.validUntil();
    }

    /**
     * Get asset code as string
     * @return the asset code as string
     */
    public String getAssetCodeAsString() {
        return assetCode.assetCode();
    }
}

