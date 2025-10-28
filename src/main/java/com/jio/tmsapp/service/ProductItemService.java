package com.jio.tmsapp.service;

import com.jio.tmsapp.domain.ProductItem;
import java.util.List;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.jio.tmsapp.domain.ProductItem}.
 */
public interface ProductItemService {
    /**
     * Save a productItem.
     *
     * @param productItem the entity to save.
     * @return the persisted entity.
     */
    ProductItem save(ProductItem productItem);

    /**
     * Updates a productItem.
     *
     * @param productItem the entity to update.
     * @return the persisted entity.
     */
    ProductItem update(ProductItem productItem);

    /**
     * Partially updates a productItem.
     *
     * @param productItem the entity to update partially.
     * @return the persisted entity.
     */
    Optional<ProductItem> partialUpdate(ProductItem productItem);

    /**
     * Get all the productItems.
     *
     * @return the list of entities.
     */
    List<ProductItem> findAll();

    /**
     * Get the "id" productItem.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<ProductItem> findOne(Long id);

    /**
     * Delete the "id" productItem.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
