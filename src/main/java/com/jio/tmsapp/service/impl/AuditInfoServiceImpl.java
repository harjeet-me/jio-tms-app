package com.jio.tmsapp.service.impl;

import com.jio.tmsapp.domain.AuditInfo;
import com.jio.tmsapp.repository.AuditInfoRepository;
import com.jio.tmsapp.service.AuditInfoService;
import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.jio.tmsapp.domain.AuditInfo}.
 */
@Service
@Transactional
public class AuditInfoServiceImpl implements AuditInfoService {

    private static final Logger LOG = LoggerFactory.getLogger(AuditInfoServiceImpl.class);

    private final AuditInfoRepository auditInfoRepository;

    public AuditInfoServiceImpl(AuditInfoRepository auditInfoRepository) {
        this.auditInfoRepository = auditInfoRepository;
    }

    @Override
    public AuditInfo save(AuditInfo auditInfo) {
        LOG.debug("Request to save AuditInfo : {}", auditInfo);
        return auditInfoRepository.save(auditInfo);
    }

    @Override
    public AuditInfo update(AuditInfo auditInfo) {
        LOG.debug("Request to update AuditInfo : {}", auditInfo);
        return auditInfoRepository.save(auditInfo);
    }

    @Override
    public Optional<AuditInfo> partialUpdate(AuditInfo auditInfo) {
        LOG.debug("Request to partially update AuditInfo : {}", auditInfo);

        return auditInfoRepository
            .findById(auditInfo.getId())
            .map(existingAuditInfo -> {
                if (auditInfo.getCreatedDate() != null) {
                    existingAuditInfo.setCreatedDate(auditInfo.getCreatedDate());
                }
                if (auditInfo.getCreatedBy() != null) {
                    existingAuditInfo.setCreatedBy(auditInfo.getCreatedBy());
                }
                if (auditInfo.getLastModifiedDate() != null) {
                    existingAuditInfo.setLastModifiedDate(auditInfo.getLastModifiedDate());
                }
                if (auditInfo.getLastModifiedBy() != null) {
                    existingAuditInfo.setLastModifiedBy(auditInfo.getLastModifiedBy());
                }

                return existingAuditInfo;
            })
            .map(auditInfoRepository::save);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AuditInfo> findAll() {
        LOG.debug("Request to get all AuditInfos");
        return auditInfoRepository.findAll();
    }

    /**
     *  Get all the auditInfos where FileEnvelope is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<AuditInfo> findAllWhereFileEnvelopeIsNull() {
        LOG.debug("Request to get all auditInfos where FileEnvelope is null");
        return StreamSupport.stream(auditInfoRepository.findAll().spliterator(), false)
            .filter(auditInfo -> auditInfo.getFileEnvelope() == null)
            .toList();
    }

    /**
     *  Get all the auditInfos where FileSystem is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<AuditInfo> findAllWhereFileSystemIsNull() {
        LOG.debug("Request to get all auditInfos where FileSystem is null");
        return StreamSupport.stream(auditInfoRepository.findAll().spliterator(), false)
            .filter(auditInfo -> auditInfo.getFileSystem() == null)
            .toList();
    }

    /**
     *  Get all the auditInfos where Email is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<AuditInfo> findAllWhereEmailIsNull() {
        LOG.debug("Request to get all auditInfos where Email is null");
        return StreamSupport.stream(auditInfoRepository.findAll().spliterator(), false)
            .filter(auditInfo -> auditInfo.getEmail() == null)
            .toList();
    }

    /**
     *  Get all the auditInfos where Conversation is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<AuditInfo> findAllWhereConversationIsNull() {
        LOG.debug("Request to get all auditInfos where Conversation is null");
        return StreamSupport.stream(auditInfoRepository.findAll().spliterator(), false)
            .filter(auditInfo -> auditInfo.getConversation() == null)
            .toList();
    }

    /**
     *  Get all the auditInfos where Message is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<AuditInfo> findAllWhereMessageIsNull() {
        LOG.debug("Request to get all auditInfos where Message is null");
        return StreamSupport.stream(auditInfoRepository.findAll().spliterator(), false)
            .filter(auditInfo -> auditInfo.getMessage() == null)
            .toList();
    }

    /**
     *  Get all the auditInfos where DynamicData is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<AuditInfo> findAllWhereDynamicDataIsNull() {
        LOG.debug("Request to get all auditInfos where DynamicData is null");
        return StreamSupport.stream(auditInfoRepository.findAll().spliterator(), false)
            .filter(auditInfo -> auditInfo.getDynamicData() == null)
            .toList();
    }

    /**
     *  Get all the auditInfos where CompanyProfile is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<AuditInfo> findAllWhereCompanyProfileIsNull() {
        LOG.debug("Request to get all auditInfos where CompanyProfile is null");
        return StreamSupport.stream(auditInfoRepository.findAll().spliterator(), false)
            .filter(auditInfo -> auditInfo.getCompanyProfile() == null)
            .toList();
    }

    /**
     *  Get all the auditInfos where Customer is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<AuditInfo> findAllWhereCustomerIsNull() {
        LOG.debug("Request to get all auditInfos where Customer is null");
        return StreamSupport.stream(auditInfoRepository.findAll().spliterator(), false)
            .filter(auditInfo -> auditInfo.getCustomer() == null)
            .toList();
    }

    /**
     *  Get all the auditInfos where Trip is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<AuditInfo> findAllWhereTripIsNull() {
        LOG.debug("Request to get all auditInfos where Trip is null");
        return StreamSupport.stream(auditInfoRepository.findAll().spliterator(), false)
            .filter(auditInfo -> auditInfo.getTrip() == null)
            .toList();
    }

    /**
     *  Get all the auditInfos where Invoice is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<AuditInfo> findAllWhereInvoiceIsNull() {
        LOG.debug("Request to get all auditInfos where Invoice is null");
        return StreamSupport.stream(auditInfoRepository.findAll().spliterator(), false)
            .filter(auditInfo -> auditInfo.getInvoice() == null)
            .toList();
    }

    /**
     *  Get all the auditInfos where Payment is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<AuditInfo> findAllWherePaymentIsNull() {
        LOG.debug("Request to get all auditInfos where Payment is null");
        return StreamSupport.stream(auditInfoRepository.findAll().spliterator(), false)
            .filter(auditInfo -> auditInfo.getPayment() == null)
            .toList();
    }

    /**
     *  Get all the auditInfos where InvoiceItem is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<AuditInfo> findAllWhereInvoiceItemIsNull() {
        LOG.debug("Request to get all auditInfos where InvoiceItem is null");
        return StreamSupport.stream(auditInfoRepository.findAll().spliterator(), false)
            .filter(auditInfo -> auditInfo.getInvoiceItem() == null)
            .toList();
    }

    /**
     *  Get all the auditInfos where ProductItem is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<AuditInfo> findAllWhereProductItemIsNull() {
        LOG.debug("Request to get all auditInfos where ProductItem is null");
        return StreamSupport.stream(auditInfoRepository.findAll().spliterator(), false)
            .filter(auditInfo -> auditInfo.getProductItem() == null)
            .toList();
    }

    /**
     *  Get all the auditInfos where AccountingProfile is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<AuditInfo> findAllWhereAccountingProfileIsNull() {
        LOG.debug("Request to get all auditInfos where AccountingProfile is null");
        return StreamSupport.stream(auditInfoRepository.findAll().spliterator(), false)
            .filter(auditInfo -> auditInfo.getAccountingProfile() == null)
            .toList();
    }

    /**
     *  Get all the auditInfos where Transaction is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<AuditInfo> findAllWhereTransactionIsNull() {
        LOG.debug("Request to get all auditInfos where Transaction is null");
        return StreamSupport.stream(auditInfoRepository.findAll().spliterator(), false)
            .filter(auditInfo -> auditInfo.getTransaction() == null)
            .toList();
    }

    /**
     *  Get all the auditInfos where TripStop is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<AuditInfo> findAllWhereTripStopIsNull() {
        LOG.debug("Request to get all auditInfos where TripStop is null");
        return StreamSupport.stream(auditInfoRepository.findAll().spliterator(), false)
            .filter(auditInfo -> auditInfo.getTripStop() == null)
            .toList();
    }

    /**
     *  Get all the auditInfos where Equipment is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<AuditInfo> findAllWhereEquipmentIsNull() {
        LOG.debug("Request to get all auditInfos where Equipment is null");
        return StreamSupport.stream(auditInfoRepository.findAll().spliterator(), false)
            .filter(auditInfo -> auditInfo.getEquipment() == null)
            .toList();
    }

    /**
     *  Get all the auditInfos where Insurance is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<AuditInfo> findAllWhereInsuranceIsNull() {
        LOG.debug("Request to get all auditInfos where Insurance is null");
        return StreamSupport.stream(auditInfoRepository.findAll().spliterator(), false)
            .filter(auditInfo -> auditInfo.getInsurance() == null)
            .toList();
    }

    /**
     *  Get all the auditInfos where ContactList is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<AuditInfo> findAllWhereContactListIsNull() {
        LOG.debug("Request to get all auditInfos where ContactList is null");
        return StreamSupport.stream(auditInfoRepository.findAll().spliterator(), false)
            .filter(auditInfo -> auditInfo.getContactList() == null)
            .toList();
    }

    /**
     *  Get all the auditInfos where Contact is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<AuditInfo> findAllWhereContactIsNull() {
        LOG.debug("Request to get all auditInfos where Contact is null");
        return StreamSupport.stream(auditInfoRepository.findAll().spliterator(), false)
            .filter(auditInfo -> auditInfo.getContact() == null)
            .toList();
    }

    /**
     *  Get all the auditInfos where Driver is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<AuditInfo> findAllWhereDriverIsNull() {
        LOG.debug("Request to get all auditInfos where Driver is null");
        return StreamSupport.stream(auditInfoRepository.findAll().spliterator(), false)
            .filter(auditInfo -> auditInfo.getDriver() == null)
            .toList();
    }

    /**
     *  Get all the auditInfos where Carrier is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<AuditInfo> findAllWhereCarrierIsNull() {
        LOG.debug("Request to get all auditInfos where Carrier is null");
        return StreamSupport.stream(auditInfoRepository.findAll().spliterator(), false)
            .filter(auditInfo -> auditInfo.getCarrier() == null)
            .toList();
    }

    /**
     *  Get all the auditInfos where Location is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<AuditInfo> findAllWhereLocationIsNull() {
        LOG.debug("Request to get all auditInfos where Location is null");
        return StreamSupport.stream(auditInfoRepository.findAll().spliterator(), false)
            .filter(auditInfo -> auditInfo.getLocation() == null)
            .toList();
    }

    /**
     *  Get all the auditInfos where Shipper is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<AuditInfo> findAllWhereShipperIsNull() {
        LOG.debug("Request to get all auditInfos where Shipper is null");
        return StreamSupport.stream(auditInfoRepository.findAll().spliterator(), false)
            .filter(auditInfo -> auditInfo.getShipper() == null)
            .toList();
    }

    /**
     *  Get all the auditInfos where Consignee is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<AuditInfo> findAllWhereConsigneeIsNull() {
        LOG.debug("Request to get all auditInfos where Consignee is null");
        return StreamSupport.stream(auditInfoRepository.findAll().spliterator(), false)
            .filter(auditInfo -> auditInfo.getConsignee() == null)
            .toList();
    }

    /**
     *  Get all the auditInfos where Report is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<AuditInfo> findAllWhereReportIsNull() {
        LOG.debug("Request to get all auditInfos where Report is null");
        return StreamSupport.stream(auditInfoRepository.findAll().spliterator(), false)
            .filter(auditInfo -> auditInfo.getReport() == null)
            .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<AuditInfo> findOne(Long id) {
        LOG.debug("Request to get AuditInfo : {}", id);
        return auditInfoRepository.findById(id);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete AuditInfo : {}", id);
        auditInfoRepository.deleteById(id);
    }
}
