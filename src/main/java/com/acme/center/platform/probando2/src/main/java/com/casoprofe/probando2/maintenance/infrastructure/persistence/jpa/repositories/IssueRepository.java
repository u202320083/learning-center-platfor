package com.casoprofe.probando2.maintenance.infrastructure.persistence.jpa.repositories;

import com.casoprofe.probando2.maintenance.domain.model.aggregates.Issue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Issue Repository
 * <p>
 * JPA repository for Issue aggregate.
 * </p>
 *
 * @author Carlos Flores
 */
@Repository
public interface IssueRepository extends JpaRepository<Issue, Long> {
}

