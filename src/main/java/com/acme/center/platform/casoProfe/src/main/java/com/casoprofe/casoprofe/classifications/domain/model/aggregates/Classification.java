package com.casoprofe.casoprofe.classifications.domain.model.aggregates;

import com.casoprofe.casoprofe.shared.domain.model.aggregates.AuditableAbstractAggregateRoot;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Getter;
import org.apache.logging.log4j.util.Strings;

/**
 * Classification aggregate root
 * @summary
 * This aggregate root represents a classification.
 * A classification contains actionType and legalType information.
 * @since 1.0
 */
@Getter
@Entity
public class Classification extends AuditableAbstractAggregateRoot<Classification> {

    @Column(nullable = false)
    private String actionType;

    @Column(nullable = false)
    private String legalType;

    /**
     * Constructor requerido por JPA
     * No debe imponer valores de dominio
     */
    protected Classification() {
        // JPA only
    }

    /**
     * Create a new classification with the given actionType and legalType
     */
    public Classification(String actionType, String legalType) {
        if (actionType == null || actionType.isBlank()) {
            throw new IllegalArgumentException("actionType cannot be null or blank");
        }
        if (legalType == null || legalType.isBlank()) {
            throw new IllegalArgumentException("legalType cannot be null or blank");
        }

        this.actionType = actionType;
        this.legalType = legalType;
    }
}
