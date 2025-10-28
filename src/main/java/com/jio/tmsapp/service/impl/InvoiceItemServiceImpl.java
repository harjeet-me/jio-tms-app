package com.jio.tmsapp.service.impl;

import com.jio.tmsapp.domain.InvoiceItem;
import com.jio.tmsapp.repository.InvoiceItemRepository;
import com.jio.tmsapp.service.InvoiceItemService;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.jio.tmsapp.domain.InvoiceItem}.
 */
@Service
@Transactional
public class InvoiceItemServiceImpl implements InvoiceItemService {

    private static final Logger LOG = LoggerFactory.getLogger(InvoiceItemServiceImpl.class);

    private final InvoiceItemRepository invoiceItemRepository;

    public InvoiceItemServiceImpl(InvoiceItemRepository invoiceItemRepository) {
        this.invoiceItemRepository = invoiceItemRepository;
    }

    @Override
    public InvoiceItem save(InvoiceItem invoiceItem) {
        LOG.debug("Request to save InvoiceItem : {}", invoiceItem);
        return invoiceItemRepository.save(invoiceItem);
    }

    @Override
    public InvoiceItem update(InvoiceItem invoiceItem) {
        LOG.debug("Request to update InvoiceItem : {}", invoiceItem);
        return invoiceItemRepository.save(invoiceItem);
    }

    @Override
    public Optional<InvoiceItem> partialUpdate(InvoiceItem invoiceItem) {
        LOG.debug("Request to partially update InvoiceItem : {}", invoiceItem);

        return invoiceItemRepository
            .findById(invoiceItem.getId())
            .map(existingInvoiceItem -> {
                if (invoiceItem.getItemName() != null) {
                    existingInvoiceItem.setItemName(invoiceItem.getItemName());
                }
                if (invoiceItem.getDescription() != null) {
                    existingInvoiceItem.setDescription(invoiceItem.getDescription());
                }
                if (invoiceItem.getQty() != null) {
                    existingInvoiceItem.setQty(invoiceItem.getQty());
                }
                if (invoiceItem.getPrice() != null) {
                    existingInvoiceItem.setPrice(invoiceItem.getPrice());
                }
                if (invoiceItem.getDiscount() != null) {
                    existingInvoiceItem.setDiscount(invoiceItem.getDiscount());
                }
                if (invoiceItem.getTotal() != null) {
                    existingInvoiceItem.setTotal(invoiceItem.getTotal());
                }

                return existingInvoiceItem;
            })
            .map(invoiceItemRepository::save);
    }

    @Override
    @Transactional(readOnly = true)
    public List<InvoiceItem> findAll() {
        LOG.debug("Request to get all InvoiceItems");
        return invoiceItemRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<InvoiceItem> findOne(Long id) {
        LOG.debug("Request to get InvoiceItem : {}", id);
        return invoiceItemRepository.findById(id);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete InvoiceItem : {}", id);
        invoiceItemRepository.deleteById(id);
    }
}
