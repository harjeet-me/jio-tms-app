package com.jio.tmsapp.service;

import com.jio.tmsapp.domain.TripStopList;
import java.util.List;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.jio.tmsapp.domain.TripStopList}.
 */
public interface TripStopListService {
    /**
     * Save a tripStopList.
     *
     * @param tripStopList the entity to save.
     * @return the persisted entity.
     */
    TripStopList save(TripStopList tripStopList);

    /**
     * Updates a tripStopList.
     *
     * @param tripStopList the entity to update.
     * @return the persisted entity.
     */
    TripStopList update(TripStopList tripStopList);

    /**
     * Partially updates a tripStopList.
     *
     * @param tripStopList the entity to update partially.
     * @return the persisted entity.
     */
    Optional<TripStopList> partialUpdate(TripStopList tripStopList);

    /**
     * Get all the tripStopLists.
     *
     * @return the list of entities.
     */
    List<TripStopList> findAll();

    /**
     * Get the "id" tripStopList.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<TripStopList> findOne(Long id);

    /**
     * Delete the "id" tripStopList.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
