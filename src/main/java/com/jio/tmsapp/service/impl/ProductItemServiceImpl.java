package com.jio.tmsapp.service.impl;

import com.jio.tmsapp.domain.ProductItem;
import com.jio.tmsapp.repository.ProductItemRepository;
import com.jio.tmsapp.service.ProductItemService;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.jio.tmsapp.domain.ProductItem}.
 */
@Service
@Transactional
public class ProductItemServiceImpl implements ProductItemService {

    private static final Logger LOG = LoggerFactory.getLogger(ProductItemServiceImpl.class);

    private final ProductItemRepository productItemRepository;

    public ProductItemServiceImpl(ProductItemRepository productItemRepository) {
        this.productItemRepository = productItemRepository;
    }

    @Override
    public ProductItem save(ProductItem productItem) {
        LOG.debug("Request to save ProductItem : {}", productItem);
        return productItemRepository.save(productItem);
    }

    @Override
    public ProductItem update(ProductItem productItem) {
        LOG.debug("Request to update ProductItem : {}", productItem);
        return productItemRepository.save(productItem);
    }

    @Override
    public Optional<ProductItem> partialUpdate(ProductItem productItem) {
        LOG.debug("Request to partially update ProductItem : {}", productItem);

        return productItemRepository
            .findById(productItem.getId())
            .map(existingProductItem -> {
                if (productItem.getItemName() != null) {
                    existingProductItem.setItemName(productItem.getItemName());
                }
                if (productItem.getDescription() != null) {
                    existingProductItem.setDescription(productItem.getDescription());
                }
                if (productItem.getDefaultQty() != null) {
                    existingProductItem.setDefaultQty(productItem.getDefaultQty());
                }
                if (productItem.getPrice() != null) {
                    existingProductItem.setPrice(productItem.getPrice());
                }

                return existingProductItem;
            })
            .map(productItemRepository::save);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductItem> findAll() {
        LOG.debug("Request to get all ProductItems");
        return productItemRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ProductItem> findOne(Long id) {
        LOG.debug("Request to get ProductItem : {}", id);
        return productItemRepository.findById(id);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete ProductItem : {}", id);
        productItemRepository.deleteById(id);
    }
}
