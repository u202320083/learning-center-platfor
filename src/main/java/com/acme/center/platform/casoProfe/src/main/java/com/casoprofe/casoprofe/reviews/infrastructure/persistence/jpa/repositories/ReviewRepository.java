package com.casoprofe.casoprofe.reviews.infrastructure.persistence.jpa.repositories;

import com.casoprofe.casoprofe.reviews.domain.model.aggregates.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * ReviewRepository
 * <p>This interface is used to interact with the database and perform CRUD and business command and query supporting operations on the Review entity.</p>
 * @see Review
 * @since 1.0
 */
@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
}

