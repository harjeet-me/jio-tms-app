package com.jio.tmsapp.repository;

import com.jio.tmsapp.domain.TripStop;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the TripStop entity.
 */
@Repository
public interface TripStopRepository extends JpaRepository<TripStop, Long> {
    default Optional<TripStop> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<TripStop> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<TripStop> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select tripStop from TripStop tripStop left join fetch tripStop.driver left join fetch tripStop.pickupLocation left join fetch tripStop.dropLocation",
        countQuery = "select count(tripStop) from TripStop tripStop"
    )
    Page<TripStop> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select tripStop from TripStop tripStop left join fetch tripStop.driver left join fetch tripStop.pickupLocation left join fetch tripStop.dropLocation"
    )
    List<TripStop> findAllWithToOneRelationships();

    @Query(
        "select tripStop from TripStop tripStop left join fetch tripStop.driver left join fetch tripStop.pickupLocation left join fetch tripStop.dropLocation where tripStop.id =:id"
    )
    Optional<TripStop> findOneWithToOneRelationships(@Param("id") Long id);
}
