package com.jio.tmsapp.service;

import com.jio.tmsapp.domain.Driver;
import java.util.List;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.jio.tmsapp.domain.Driver}.
 */
public interface DriverService {
    /**
     * Save a driver.
     *
     * @param driver the entity to save.
     * @return the persisted entity.
     */
    Driver save(Driver driver);

    /**
     * Updates a driver.
     *
     * @param driver the entity to update.
     * @return the persisted entity.
     */
    Driver update(Driver driver);

    /**
     * Partially updates a driver.
     *
     * @param driver the entity to update partially.
     * @return the persisted entity.
     */
    Optional<Driver> partialUpdate(Driver driver);

    /**
     * Get all the drivers.
     *
     * @return the list of entities.
     */
    List<Driver> findAll();

    /**
     * Get the "id" driver.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<Driver> findOne(Long id);

    /**
     * Delete the "id" driver.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
