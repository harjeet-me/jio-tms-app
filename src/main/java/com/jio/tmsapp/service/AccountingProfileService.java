package com.jio.tmsapp.service;

import com.jio.tmsapp.domain.AccountingProfile;
import java.util.List;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.jio.tmsapp.domain.AccountingProfile}.
 */
public interface AccountingProfileService {
    /**
     * Save a accountingProfile.
     *
     * @param accountingProfile the entity to save.
     * @return the persisted entity.
     */
    AccountingProfile save(AccountingProfile accountingProfile);

    /**
     * Updates a accountingProfile.
     *
     * @param accountingProfile the entity to update.
     * @return the persisted entity.
     */
    AccountingProfile update(AccountingProfile accountingProfile);

    /**
     * Partially updates a accountingProfile.
     *
     * @param accountingProfile the entity to update partially.
     * @return the persisted entity.
     */
    Optional<AccountingProfile> partialUpdate(AccountingProfile accountingProfile);

    /**
     * Get all the accountingProfiles.
     *
     * @return the list of entities.
     */
    List<AccountingProfile> findAll();

    /**
     * Get the "id" accountingProfile.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<AccountingProfile> findOne(Long id);

    /**
     * Delete the "id" accountingProfile.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
