package com.jio.tmsapp.service;

import com.jio.tmsapp.domain.DynamicObject;
import java.util.List;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.jio.tmsapp.domain.DynamicObject}.
 */
public interface DynamicObjectService {
    /**
     * Save a dynamicObject.
     *
     * @param dynamicObject the entity to save.
     * @return the persisted entity.
     */
    DynamicObject save(DynamicObject dynamicObject);

    /**
     * Updates a dynamicObject.
     *
     * @param dynamicObject the entity to update.
     * @return the persisted entity.
     */
    DynamicObject update(DynamicObject dynamicObject);

    /**
     * Partially updates a dynamicObject.
     *
     * @param dynamicObject the entity to update partially.
     * @return the persisted entity.
     */
    Optional<DynamicObject> partialUpdate(DynamicObject dynamicObject);

    /**
     * Get all the dynamicObjects.
     *
     * @return the list of entities.
     */
    List<DynamicObject> findAll();

    /**
     * Get the "id" dynamicObject.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<DynamicObject> findOne(Long id);

    /**
     * Delete the "id" dynamicObject.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
