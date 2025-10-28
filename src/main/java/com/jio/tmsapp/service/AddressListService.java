package com.jio.tmsapp.service;

import com.jio.tmsapp.domain.AddressList;
import java.util.List;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.jio.tmsapp.domain.AddressList}.
 */
public interface AddressListService {
    /**
     * Save a addressList.
     *
     * @param addressList the entity to save.
     * @return the persisted entity.
     */
    AddressList save(AddressList addressList);

    /**
     * Updates a addressList.
     *
     * @param addressList the entity to update.
     * @return the persisted entity.
     */
    AddressList update(AddressList addressList);

    /**
     * Partially updates a addressList.
     *
     * @param addressList the entity to update partially.
     * @return the persisted entity.
     */
    Optional<AddressList> partialUpdate(AddressList addressList);

    /**
     * Get all the addressLists.
     *
     * @return the list of entities.
     */
    List<AddressList> findAll();

    /**
     * Get all the AddressList where Customer is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<AddressList> findAllWhereCustomerIsNull();
    /**
     * Get all the AddressList where Carrier is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<AddressList> findAllWhereCarrierIsNull();

    /**
     * Get the "id" addressList.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<AddressList> findOne(Long id);

    /**
     * Delete the "id" addressList.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
