package com.jio.tmsapp.service.impl;

import com.jio.tmsapp.domain.InvoiceHistory;
import com.jio.tmsapp.repository.InvoiceHistoryRepository;
import com.jio.tmsapp.service.InvoiceHistoryService;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.jio.tmsapp.domain.InvoiceHistory}.
 */
@Service
@Transactional
public class InvoiceHistoryServiceImpl implements InvoiceHistoryService {

    private static final Logger LOG = LoggerFactory.getLogger(InvoiceHistoryServiceImpl.class);

    private final InvoiceHistoryRepository invoiceHistoryRepository;

    public InvoiceHistoryServiceImpl(InvoiceHistoryRepository invoiceHistoryRepository) {
        this.invoiceHistoryRepository = invoiceHistoryRepository;
    }

    @Override
    public InvoiceHistory save(InvoiceHistory invoiceHistory) {
        LOG.debug("Request to save InvoiceHistory : {}", invoiceHistory);
        return invoiceHistoryRepository.save(invoiceHistory);
    }

    @Override
    public InvoiceHistory update(InvoiceHistory invoiceHistory) {
        LOG.debug("Request to update InvoiceHistory : {}", invoiceHistory);
        return invoiceHistoryRepository.save(invoiceHistory);
    }

    @Override
    public Optional<InvoiceHistory> partialUpdate(InvoiceHistory invoiceHistory) {
        LOG.debug("Request to partially update InvoiceHistory : {}", invoiceHistory);

        return invoiceHistoryRepository
            .findById(invoiceHistory.getId())
            .map(existingInvoiceHistory -> {
                if (invoiceHistory.getStatus() != null) {
                    existingInvoiceHistory.setStatus(invoiceHistory.getStatus());
                }
                if (invoiceHistory.getComment() != null) {
                    existingInvoiceHistory.setComment(invoiceHistory.getComment());
                }

                return existingInvoiceHistory;
            })
            .map(invoiceHistoryRepository::save);
    }

    @Override
    @Transactional(readOnly = true)
    public List<InvoiceHistory> findAll() {
        LOG.debug("Request to get all InvoiceHistories");
        return invoiceHistoryRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<InvoiceHistory> findOne(Long id) {
        LOG.debug("Request to get InvoiceHistory : {}", id);
        return invoiceHistoryRepository.findById(id);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete InvoiceHistory : {}", id);
        invoiceHistoryRepository.deleteById(id);
    }
}
