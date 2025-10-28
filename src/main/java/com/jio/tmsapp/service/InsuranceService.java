package com.jio.tmsapp.service;

import com.jio.tmsapp.domain.Insurance;
import java.util.List;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.jio.tmsapp.domain.Insurance}.
 */
public interface InsuranceService {
    /**
     * Save a insurance.
     *
     * @param insurance the entity to save.
     * @return the persisted entity.
     */
    Insurance save(Insurance insurance);

    /**
     * Updates a insurance.
     *
     * @param insurance the entity to update.
     * @return the persisted entity.
     */
    Insurance update(Insurance insurance);

    /**
     * Partially updates a insurance.
     *
     * @param insurance the entity to update partially.
     * @return the persisted entity.
     */
    Optional<Insurance> partialUpdate(Insurance insurance);

    /**
     * Get all the insurances.
     *
     * @return the list of entities.
     */
    List<Insurance> findAll();

    /**
     * Get all the Insurance where Equipment is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<Insurance> findAllWhereEquipmentIsNull();
    /**
     * Get all the Insurance where Carrier is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<Insurance> findAllWhereCarrierIsNull();

    /**
     * Get the "id" insurance.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<Insurance> findOne(Long id);

    /**
     * Delete the "id" insurance.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
