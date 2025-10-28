package com.jio.tmsapp.service.impl;

import com.jio.tmsapp.domain.Insurance;
import com.jio.tmsapp.repository.InsuranceRepository;
import com.jio.tmsapp.service.InsuranceService;
import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.jio.tmsapp.domain.Insurance}.
 */
@Service
@Transactional
public class InsuranceServiceImpl implements InsuranceService {

    private static final Logger LOG = LoggerFactory.getLogger(InsuranceServiceImpl.class);

    private final InsuranceRepository insuranceRepository;

    public InsuranceServiceImpl(InsuranceRepository insuranceRepository) {
        this.insuranceRepository = insuranceRepository;
    }

    @Override
    public Insurance save(Insurance insurance) {
        LOG.debug("Request to save Insurance : {}", insurance);
        return insuranceRepository.save(insurance);
    }

    @Override
    public Insurance update(Insurance insurance) {
        LOG.debug("Request to update Insurance : {}", insurance);
        return insuranceRepository.save(insurance);
    }

    @Override
    public Optional<Insurance> partialUpdate(Insurance insurance) {
        LOG.debug("Request to partially update Insurance : {}", insurance);

        return insuranceRepository
            .findById(insurance.getId())
            .map(existingInsurance -> {
                if (insurance.getProviderName() != null) {
                    existingInsurance.setProviderName(insurance.getProviderName());
                }
                if (insurance.getIssueDate() != null) {
                    existingInsurance.setIssueDate(insurance.getIssueDate());
                }
                if (insurance.getExpiryDate() != null) {
                    existingInsurance.setExpiryDate(insurance.getExpiryDate());
                }
                if (insurance.getPolicyDocument() != null) {
                    existingInsurance.setPolicyDocument(insurance.getPolicyDocument());
                }
                if (insurance.getPolicyDocumentContentType() != null) {
                    existingInsurance.setPolicyDocumentContentType(insurance.getPolicyDocumentContentType());
                }
                if (insurance.getCoverageStatement() != null) {
                    existingInsurance.setCoverageStatement(insurance.getCoverageStatement());
                }

                return existingInsurance;
            })
            .map(insuranceRepository::save);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Insurance> findAll() {
        LOG.debug("Request to get all Insurances");
        return insuranceRepository.findAll();
    }

    /**
     *  Get all the insurances where Equipment is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<Insurance> findAllWhereEquipmentIsNull() {
        LOG.debug("Request to get all insurances where Equipment is null");
        return StreamSupport.stream(insuranceRepository.findAll().spliterator(), false)
            .filter(insurance -> insurance.getEquipment() == null)
            .toList();
    }

    /**
     *  Get all the insurances where Carrier is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<Insurance> findAllWhereCarrierIsNull() {
        LOG.debug("Request to get all insurances where Carrier is null");
        return StreamSupport.stream(insuranceRepository.findAll().spliterator(), false)
            .filter(insurance -> insurance.getCarrier() == null)
            .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Insurance> findOne(Long id) {
        LOG.debug("Request to get Insurance : {}", id);
        return insuranceRepository.findById(id);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Insurance : {}", id);
        insuranceRepository.deleteById(id);
    }
}
