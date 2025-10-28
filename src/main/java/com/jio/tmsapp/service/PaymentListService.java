package com.jio.tmsapp.service;

import com.jio.tmsapp.domain.PaymentList;
import java.util.List;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.jio.tmsapp.domain.PaymentList}.
 */
public interface PaymentListService {
    /**
     * Save a paymentList.
     *
     * @param paymentList the entity to save.
     * @return the persisted entity.
     */
    PaymentList save(PaymentList paymentList);

    /**
     * Updates a paymentList.
     *
     * @param paymentList the entity to update.
     * @return the persisted entity.
     */
    PaymentList update(PaymentList paymentList);

    /**
     * Partially updates a paymentList.
     *
     * @param paymentList the entity to update partially.
     * @return the persisted entity.
     */
    Optional<PaymentList> partialUpdate(PaymentList paymentList);

    /**
     * Get all the paymentLists.
     *
     * @return the list of entities.
     */
    List<PaymentList> findAll();

    /**
     * Get the "id" paymentList.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<PaymentList> findOne(Long id);

    /**
     * Delete the "id" paymentList.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
