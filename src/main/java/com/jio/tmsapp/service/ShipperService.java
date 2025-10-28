package com.jio.tmsapp.service;

import com.jio.tmsapp.domain.Shipper;
import java.util.List;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.jio.tmsapp.domain.Shipper}.
 */
public interface ShipperService {
    /**
     * Save a shipper.
     *
     * @param shipper the entity to save.
     * @return the persisted entity.
     */
    Shipper save(Shipper shipper);

    /**
     * Updates a shipper.
     *
     * @param shipper the entity to update.
     * @return the persisted entity.
     */
    Shipper update(Shipper shipper);

    /**
     * Partially updates a shipper.
     *
     * @param shipper the entity to update partially.
     * @return the persisted entity.
     */
    Optional<Shipper> partialUpdate(Shipper shipper);

    /**
     * Get all the shippers.
     *
     * @return the list of entities.
     */
    List<Shipper> findAll();

    /**
     * Get the "id" shipper.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<Shipper> findOne(Long id);

    /**
     * Delete the "id" shipper.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
