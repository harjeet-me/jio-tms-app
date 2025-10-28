package com.jio.tmsapp.service;

import com.jio.tmsapp.domain.Discrim;
import java.util.List;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.jio.tmsapp.domain.Discrim}.
 */
public interface DiscrimService {
    /**
     * Save a discrim.
     *
     * @param discrim the entity to save.
     * @return the persisted entity.
     */
    Discrim save(Discrim discrim);

    /**
     * Updates a discrim.
     *
     * @param discrim the entity to update.
     * @return the persisted entity.
     */
    Discrim update(Discrim discrim);

    /**
     * Partially updates a discrim.
     *
     * @param discrim the entity to update partially.
     * @return the persisted entity.
     */
    Optional<Discrim> partialUpdate(Discrim discrim);

    /**
     * Get all the discrims.
     *
     * @return the list of entities.
     */
    List<Discrim> findAll();

    /**
     * Get the "id" discrim.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<Discrim> findOne(Long id);

    /**
     * Delete the "id" discrim.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
