package com.jio.tmsapp.service;

import com.jio.tmsapp.domain.Commodity;
import java.util.List;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.jio.tmsapp.domain.Commodity}.
 */
public interface CommodityService {
    /**
     * Save a commodity.
     *
     * @param commodity the entity to save.
     * @return the persisted entity.
     */
    Commodity save(Commodity commodity);

    /**
     * Updates a commodity.
     *
     * @param commodity the entity to update.
     * @return the persisted entity.
     */
    Commodity update(Commodity commodity);

    /**
     * Partially updates a commodity.
     *
     * @param commodity the entity to update partially.
     * @return the persisted entity.
     */
    Optional<Commodity> partialUpdate(Commodity commodity);

    /**
     * Get all the commodities.
     *
     * @return the list of entities.
     */
    List<Commodity> findAll();

    /**
     * Get all the Commodity where Trip is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<Commodity> findAllWhereTripIsNull();

    /**
     * Get the "id" commodity.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<Commodity> findOne(Long id);

    /**
     * Delete the "id" commodity.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
