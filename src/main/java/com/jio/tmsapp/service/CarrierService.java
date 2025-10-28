package com.jio.tmsapp.service;

import com.jio.tmsapp.domain.Carrier;
import java.util.List;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.jio.tmsapp.domain.Carrier}.
 */
public interface CarrierService {
    /**
     * Save a carrier.
     *
     * @param carrier the entity to save.
     * @return the persisted entity.
     */
    Carrier save(Carrier carrier);

    /**
     * Updates a carrier.
     *
     * @param carrier the entity to update.
     * @return the persisted entity.
     */
    Carrier update(Carrier carrier);

    /**
     * Partially updates a carrier.
     *
     * @param carrier the entity to update partially.
     * @return the persisted entity.
     */
    Optional<Carrier> partialUpdate(Carrier carrier);

    /**
     * Get all the carriers.
     *
     * @return the list of entities.
     */
    List<Carrier> findAll();

    /**
     * Get the "id" carrier.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<Carrier> findOne(Long id);

    /**
     * Delete the "id" carrier.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
