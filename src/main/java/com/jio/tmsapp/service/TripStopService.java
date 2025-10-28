package com.jio.tmsapp.service;

import com.jio.tmsapp.domain.TripStop;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.jio.tmsapp.domain.TripStop}.
 */
public interface TripStopService {
    /**
     * Save a tripStop.
     *
     * @param tripStop the entity to save.
     * @return the persisted entity.
     */
    TripStop save(TripStop tripStop);

    /**
     * Updates a tripStop.
     *
     * @param tripStop the entity to update.
     * @return the persisted entity.
     */
    TripStop update(TripStop tripStop);

    /**
     * Partially updates a tripStop.
     *
     * @param tripStop the entity to update partially.
     * @return the persisted entity.
     */
    Optional<TripStop> partialUpdate(TripStop tripStop);

    /**
     * Get all the tripStops.
     *
     * @return the list of entities.
     */
    List<TripStop> findAll();

    /**
     * Get all the tripStops with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<TripStop> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" tripStop.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<TripStop> findOne(Long id);

    /**
     * Delete the "id" tripStop.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
