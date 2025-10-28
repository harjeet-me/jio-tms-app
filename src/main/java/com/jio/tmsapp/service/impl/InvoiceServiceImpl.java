package com.jio.tmsapp.service.impl;

import com.jio.tmsapp.domain.Invoice;
import com.jio.tmsapp.repository.InvoiceRepository;
import com.jio.tmsapp.service.InvoiceService;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.jio.tmsapp.domain.Invoice}.
 */
@Service
@Transactional
public class InvoiceServiceImpl implements InvoiceService {

    private static final Logger LOG = LoggerFactory.getLogger(InvoiceServiceImpl.class);

    private final InvoiceRepository invoiceRepository;

    public InvoiceServiceImpl(InvoiceRepository invoiceRepository) {
        this.invoiceRepository = invoiceRepository;
    }

    @Override
    public Invoice save(Invoice invoice) {
        LOG.debug("Request to save Invoice : {}", invoice);
        return invoiceRepository.save(invoice);
    }

    @Override
    public Invoice update(Invoice invoice) {
        LOG.debug("Request to update Invoice : {}", invoice);
        return invoiceRepository.save(invoice);
    }

    @Override
    public Optional<Invoice> partialUpdate(Invoice invoice) {
        LOG.debug("Request to partially update Invoice : {}", invoice);

        return invoiceRepository
            .findById(invoice.getId())
            .map(existingInvoice -> {
                if (invoice.getOrderNo() != null) {
                    existingInvoice.setOrderNo(invoice.getOrderNo());
                }
                if (invoice.getInvoiceNo() != null) {
                    existingInvoice.setInvoiceNo(invoice.getInvoiceNo());
                }
                if (invoice.getTaxRate() != null) {
                    existingInvoice.setTaxRate(invoice.getTaxRate());
                }
                if (invoice.getTaxType() != null) {
                    existingInvoice.setTaxType(invoice.getTaxType());
                }
                if (invoice.getCurrency() != null) {
                    existingInvoice.setCurrency(invoice.getCurrency());
                }
                if (invoice.getInvoiceTaxTotal() != null) {
                    existingInvoice.setInvoiceTaxTotal(invoice.getInvoiceTaxTotal());
                }
                if (invoice.getInvoiceSubTotal() != null) {
                    existingInvoice.setInvoiceSubTotal(invoice.getInvoiceSubTotal());
                }
                if (invoice.getInvoiceTotal() != null) {
                    existingInvoice.setInvoiceTotal(invoice.getInvoiceTotal());
                }
                if (invoice.getInvoiceDate() != null) {
                    existingInvoice.setInvoiceDate(invoice.getInvoiceDate());
                }
                if (invoice.getInvoicePaidDate() != null) {
                    existingInvoice.setInvoicePaidDate(invoice.getInvoicePaidDate());
                }
                if (invoice.getRefOption1() != null) {
                    existingInvoice.setRefOption1(invoice.getRefOption1());
                }
                if (invoice.getRefValue1() != null) {
                    existingInvoice.setRefValue1(invoice.getRefValue1());
                }
                if (invoice.getRefOption2() != null) {
                    existingInvoice.setRefOption2(invoice.getRefOption2());
                }
                if (invoice.getRefValue2() != null) {
                    existingInvoice.setRefValue2(invoice.getRefValue2());
                }
                if (invoice.getRefOption3() != null) {
                    existingInvoice.setRefOption3(invoice.getRefOption3());
                }
                if (invoice.getRefValue3() != null) {
                    existingInvoice.setRefValue3(invoice.getRefValue3());
                }
                if (invoice.getPayRefNo() != null) {
                    existingInvoice.setPayRefNo(invoice.getPayRefNo());
                }
                if (invoice.getInvoiceDueDate() != null) {
                    existingInvoice.setInvoiceDueDate(invoice.getInvoiceDueDate());
                }
                if (invoice.getStatus() != null) {
                    existingInvoice.setStatus(invoice.getStatus());
                }
                if (invoice.getInvoicePdf() != null) {
                    existingInvoice.setInvoicePdf(invoice.getInvoicePdf());
                }
                if (invoice.getInvoicePdfContentType() != null) {
                    existingInvoice.setInvoicePdfContentType(invoice.getInvoicePdfContentType());
                }
                if (invoice.getRemarks() != null) {
                    existingInvoice.setRemarks(invoice.getRemarks());
                }
                if (invoice.getCustomerInfo() != null) {
                    existingInvoice.setCustomerInfo(invoice.getCustomerInfo());
                }
                if (invoice.getPayterm() != null) {
                    existingInvoice.setPayterm(invoice.getPayterm());
                }
                if (invoice.getBalance() != null) {
                    existingInvoice.setBalance(invoice.getBalance());
                }
                if (invoice.getAdvance() != null) {
                    existingInvoice.setAdvance(invoice.getAdvance());
                }
                if (invoice.getDiscount() != null) {
                    existingInvoice.setDiscount(invoice.getDiscount());
                }

                return existingInvoice;
            })
            .map(invoiceRepository::save);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Invoice> findAll(Pageable pageable) {
        LOG.debug("Request to get all Invoices");
        return invoiceRepository.findAll(pageable);
    }

    public Page<Invoice> findAllWithEagerRelationships(Pageable pageable) {
        return invoiceRepository.findAllWithEagerRelationships(pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Invoice> findOne(Long id) {
        LOG.debug("Request to get Invoice : {}", id);
        return invoiceRepository.findOneWithEagerRelationships(id);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Invoice : {}", id);
        invoiceRepository.deleteById(id);
    }
}
