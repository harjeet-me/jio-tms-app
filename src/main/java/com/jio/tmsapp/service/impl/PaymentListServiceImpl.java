package com.jio.tmsapp.service.impl;

import com.jio.tmsapp.domain.PaymentList;
import com.jio.tmsapp.repository.PaymentListRepository;
import com.jio.tmsapp.service.PaymentListService;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.jio.tmsapp.domain.PaymentList}.
 */
@Service
@Transactional
public class PaymentListServiceImpl implements PaymentListService {

    private static final Logger LOG = LoggerFactory.getLogger(PaymentListServiceImpl.class);

    private final PaymentListRepository paymentListRepository;

    public PaymentListServiceImpl(PaymentListRepository paymentListRepository) {
        this.paymentListRepository = paymentListRepository;
    }

    @Override
    public PaymentList save(PaymentList paymentList) {
        LOG.debug("Request to save PaymentList : {}", paymentList);
        return paymentListRepository.save(paymentList);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PaymentList> findAll() {
        LOG.debug("Request to get all PaymentLists");
        return paymentListRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<PaymentList> findOne(Long id) {
        LOG.debug("Request to get PaymentList : {}", id);
        return paymentListRepository.findById(id);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete PaymentList : {}", id);
        paymentListRepository.deleteById(id);
    }
}
