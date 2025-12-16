package com.examen1.monitoring.infrastructure.persistence.jpa.repositories;

import com.examen1.monitoring.domain.model.aggregates.MaintenanceTask;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Maintenance Task Repository
 * <p>
 * JPA repository for the MaintenanceTask aggregate root.
 * </p>
 *
 * @author [Your Name]
 */
@Repository
public interface MaintenanceTaskRepository extends JpaRepository<MaintenanceTask, Long> {
}

