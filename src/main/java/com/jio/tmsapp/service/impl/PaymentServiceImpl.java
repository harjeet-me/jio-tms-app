package com.jio.tmsapp.service.impl;

import com.jio.tmsapp.domain.Payment;
import com.jio.tmsapp.repository.PaymentRepository;
import com.jio.tmsapp.service.PaymentService;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.jio.tmsapp.domain.Payment}.
 */
@Service
@Transactional
public class PaymentServiceImpl implements PaymentService {

    private static final Logger LOG = LoggerFactory.getLogger(PaymentServiceImpl.class);

    private final PaymentRepository paymentRepository;

    public PaymentServiceImpl(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    @Override
    public Payment save(Payment payment) {
        LOG.debug("Request to save Payment : {}", payment);
        return paymentRepository.save(payment);
    }

    @Override
    public Payment update(Payment payment) {
        LOG.debug("Request to update Payment : {}", payment);
        return paymentRepository.save(payment);
    }

    @Override
    public Optional<Payment> partialUpdate(Payment payment) {
        LOG.debug("Request to partially update Payment : {}", payment);

        return paymentRepository
            .findById(payment.getId())
            .map(existingPayment -> {
                if (payment.getInvoiceNo() != null) {
                    existingPayment.setInvoiceNo(payment.getInvoiceNo());
                }
                if (payment.getPayDate() != null) {
                    existingPayment.setPayDate(payment.getPayDate());
                }
                if (payment.getPayRefNo() != null) {
                    existingPayment.setPayRefNo(payment.getPayRefNo());
                }
                if (payment.getMode() != null) {
                    existingPayment.setMode(payment.getMode());
                }
                if (payment.getAmmount() != null) {
                    existingPayment.setAmmount(payment.getAmmount());
                }
                if (payment.getUnusedAmmount() != null) {
                    existingPayment.setUnusedAmmount(payment.getUnusedAmmount());
                }

                return existingPayment;
            })
            .map(paymentRepository::save);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Payment> findAll() {
        LOG.debug("Request to get all Payments");
        return paymentRepository.findAll();
    }

    public Page<Payment> findAllWithEagerRelationships(Pageable pageable) {
        return paymentRepository.findAllWithEagerRelationships(pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Payment> findOne(Long id) {
        LOG.debug("Request to get Payment : {}", id);
        return paymentRepository.findOneWithEagerRelationships(id);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Payment : {}", id);
        paymentRepository.deleteById(id);
    }
}
