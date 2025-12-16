package com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.emergency.infrastructure.persistence.jpa.repositories;

import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.emergency.domain.model.aggregates.EvacuationOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * EvacuationOrderRepository
 * <p>This interface is used to interact with the database and perform CRUD and business command and query supporting operations on the EvacuationOrder entity.</p>
 */
@Repository
public interface EvacuationOrderRepository extends JpaRepository<EvacuationOrder, Long> {
}

