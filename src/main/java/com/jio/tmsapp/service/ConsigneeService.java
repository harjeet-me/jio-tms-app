package com.jio.tmsapp.service;

import com.jio.tmsapp.domain.Consignee;
import java.util.List;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.jio.tmsapp.domain.Consignee}.
 */
public interface ConsigneeService {
    /**
     * Save a consignee.
     *
     * @param consignee the entity to save.
     * @return the persisted entity.
     */
    Consignee save(Consignee consignee);

    /**
     * Updates a consignee.
     *
     * @param consignee the entity to update.
     * @return the persisted entity.
     */
    Consignee update(Consignee consignee);

    /**
     * Partially updates a consignee.
     *
     * @param consignee the entity to update partially.
     * @return the persisted entity.
     */
    Optional<Consignee> partialUpdate(Consignee consignee);

    /**
     * Get all the consignees.
     *
     * @return the list of entities.
     */
    List<Consignee> findAll();

    /**
     * Get the "id" consignee.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<Consignee> findOne(Long id);

    /**
     * Delete the "id" consignee.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
