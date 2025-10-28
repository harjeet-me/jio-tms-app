package com.jio.tmsapp.service;

import com.jio.tmsapp.domain.Equipment;
import java.util.List;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.jio.tmsapp.domain.Equipment}.
 */
public interface EquipmentService {
    /**
     * Save a equipment.
     *
     * @param equipment the entity to save.
     * @return the persisted entity.
     */
    Equipment save(Equipment equipment);

    /**
     * Updates a equipment.
     *
     * @param equipment the entity to update.
     * @return the persisted entity.
     */
    Equipment update(Equipment equipment);

    /**
     * Partially updates a equipment.
     *
     * @param equipment the entity to update partially.
     * @return the persisted entity.
     */
    Optional<Equipment> partialUpdate(Equipment equipment);

    /**
     * Get all the equipment.
     *
     * @return the list of entities.
     */
    List<Equipment> findAll();

    /**
     * Get the "id" equipment.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<Equipment> findOne(Long id);

    /**
     * Delete the "id" equipment.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
