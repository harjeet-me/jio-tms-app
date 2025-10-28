package com.jio.tmsapp.service;

import com.jio.tmsapp.domain.CompanyProfile;
import java.util.List;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.jio.tmsapp.domain.CompanyProfile}.
 */
public interface CompanyProfileService {
    /**
     * Save a companyProfile.
     *
     * @param companyProfile the entity to save.
     * @return the persisted entity.
     */
    CompanyProfile save(CompanyProfile companyProfile);

    /**
     * Updates a companyProfile.
     *
     * @param companyProfile the entity to update.
     * @return the persisted entity.
     */
    CompanyProfile update(CompanyProfile companyProfile);

    /**
     * Partially updates a companyProfile.
     *
     * @param companyProfile the entity to update partially.
     * @return the persisted entity.
     */
    Optional<CompanyProfile> partialUpdate(CompanyProfile companyProfile);

    /**
     * Get all the companyProfiles.
     *
     * @return the list of entities.
     */
    List<CompanyProfile> findAll();

    /**
     * Get the "id" companyProfile.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<CompanyProfile> findOne(Long id);

    /**
     * Delete the "id" companyProfile.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
