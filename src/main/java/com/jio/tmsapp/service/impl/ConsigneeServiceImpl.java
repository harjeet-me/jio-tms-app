package com.jio.tmsapp.service.impl;

import com.jio.tmsapp.domain.Consignee;
import com.jio.tmsapp.repository.ConsigneeRepository;
import com.jio.tmsapp.service.ConsigneeService;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.jio.tmsapp.domain.Consignee}.
 */
@Service
@Transactional
public class ConsigneeServiceImpl implements ConsigneeService {

    private static final Logger LOG = LoggerFactory.getLogger(ConsigneeServiceImpl.class);

    private final ConsigneeRepository consigneeRepository;

    public ConsigneeServiceImpl(ConsigneeRepository consigneeRepository) {
        this.consigneeRepository = consigneeRepository;
    }

    @Override
    public Consignee save(Consignee consignee) {
        LOG.debug("Request to save Consignee : {}", consignee);
        return consigneeRepository.save(consignee);
    }

    @Override
    public Consignee update(Consignee consignee) {
        LOG.debug("Request to update Consignee : {}", consignee);
        return consigneeRepository.save(consignee);
    }

    @Override
    public Optional<Consignee> partialUpdate(Consignee consignee) {
        LOG.debug("Request to partially update Consignee : {}", consignee);

        return consigneeRepository
            .findById(consignee.getId())
            .map(existingConsignee -> {
                if (consignee.getCompany() != null) {
                    existingConsignee.setCompany(consignee.getCompany());
                }
                if (consignee.getAddress() != null) {
                    existingConsignee.setAddress(consignee.getAddress());
                }
                if (consignee.getStreetAddress() != null) {
                    existingConsignee.setStreetAddress(consignee.getStreetAddress());
                }
                if (consignee.getCity() != null) {
                    existingConsignee.setCity(consignee.getCity());
                }
                if (consignee.getStateProvince() != null) {
                    existingConsignee.setStateProvince(consignee.getStateProvince());
                }
                if (consignee.getCountry() != null) {
                    existingConsignee.setCountry(consignee.getCountry());
                }
                if (consignee.getPostalCode() != null) {
                    existingConsignee.setPostalCode(consignee.getPostalCode());
                }
                if (consignee.getEmail() != null) {
                    existingConsignee.setEmail(consignee.getEmail());
                }
                if (consignee.getPhoneNumber() != null) {
                    existingConsignee.setPhoneNumber(consignee.getPhoneNumber());
                }
                if (consignee.getDot() != null) {
                    existingConsignee.setDot(consignee.getDot());
                }
                if (consignee.getMc() != null) {
                    existingConsignee.setMc(consignee.getMc());
                }
                if (consignee.getTaxId() != null) {
                    existingConsignee.setTaxId(consignee.getTaxId());
                }

                return existingConsignee;
            })
            .map(consigneeRepository::save);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Consignee> findAll() {
        LOG.debug("Request to get all Consignees");
        return consigneeRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Consignee> findOne(Long id) {
        LOG.debug("Request to get Consignee : {}", id);
        return consigneeRepository.findById(id);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Consignee : {}", id);
        consigneeRepository.deleteById(id);
    }
}
