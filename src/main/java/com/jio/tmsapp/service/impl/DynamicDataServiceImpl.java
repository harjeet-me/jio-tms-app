package com.jio.tmsapp.service.impl;

import com.jio.tmsapp.domain.DynamicData;
import com.jio.tmsapp.repository.DynamicDataRepository;
import com.jio.tmsapp.service.DynamicDataService;
import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.jio.tmsapp.domain.DynamicData}.
 */
@Service
@Transactional
public class DynamicDataServiceImpl implements DynamicDataService {

    private static final Logger LOG = LoggerFactory.getLogger(DynamicDataServiceImpl.class);

    private final DynamicDataRepository dynamicDataRepository;

    public DynamicDataServiceImpl(DynamicDataRepository dynamicDataRepository) {
        this.dynamicDataRepository = dynamicDataRepository;
    }

    @Override
    public DynamicData save(DynamicData dynamicData) {
        LOG.debug("Request to save DynamicData : {}", dynamicData);
        return dynamicDataRepository.save(dynamicData);
    }

    @Override
    public DynamicData update(DynamicData dynamicData) {
        LOG.debug("Request to update DynamicData : {}", dynamicData);
        return dynamicDataRepository.save(dynamicData);
    }

    @Override
    public Optional<DynamicData> partialUpdate(DynamicData dynamicData) {
        LOG.debug("Request to partially update DynamicData : {}", dynamicData);

        return dynamicDataRepository
            .findById(dynamicData.getId())
            .map(existingDynamicData -> {
                if (dynamicData.getDesc() != null) {
                    existingDynamicData.setDesc(dynamicData.getDesc());
                }

                return existingDynamicData;
            })
            .map(dynamicDataRepository::save);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DynamicData> findAll() {
        LOG.debug("Request to get all DynamicData");
        return dynamicDataRepository.findAll();
    }

    /**
     *  Get all the dynamicData where FileEnvelope is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<DynamicData> findAllWhereFileEnvelopeIsNull() {
        LOG.debug("Request to get all dynamicData where FileEnvelope is null");
        return StreamSupport.stream(dynamicDataRepository.findAll().spliterator(), false)
            .filter(dynamicData -> dynamicData.getFileEnvelope() == null)
            .toList();
    }

    /**
     *  Get all the dynamicData where FileSystem is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<DynamicData> findAllWhereFileSystemIsNull() {
        LOG.debug("Request to get all dynamicData where FileSystem is null");
        return StreamSupport.stream(dynamicDataRepository.findAll().spliterator(), false)
            .filter(dynamicData -> dynamicData.getFileSystem() == null)
            .toList();
    }

    /**
     *  Get all the dynamicData where Email is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<DynamicData> findAllWhereEmailIsNull() {
        LOG.debug("Request to get all dynamicData where Email is null");
        return StreamSupport.stream(dynamicDataRepository.findAll().spliterator(), false)
            .filter(dynamicData -> dynamicData.getEmail() == null)
            .toList();
    }

    /**
     *  Get all the dynamicData where Conversation is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<DynamicData> findAllWhereConversationIsNull() {
        LOG.debug("Request to get all dynamicData where Conversation is null");
        return StreamSupport.stream(dynamicDataRepository.findAll().spliterator(), false)
            .filter(dynamicData -> dynamicData.getConversation() == null)
            .toList();
    }

    /**
     *  Get all the dynamicData where CompanyProfile is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<DynamicData> findAllWhereCompanyProfileIsNull() {
        LOG.debug("Request to get all dynamicData where CompanyProfile is null");
        return StreamSupport.stream(dynamicDataRepository.findAll().spliterator(), false)
            .filter(dynamicData -> dynamicData.getCompanyProfile() == null)
            .toList();
    }

    /**
     *  Get all the dynamicData where Customer is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<DynamicData> findAllWhereCustomerIsNull() {
        LOG.debug("Request to get all dynamicData where Customer is null");
        return StreamSupport.stream(dynamicDataRepository.findAll().spliterator(), false)
            .filter(dynamicData -> dynamicData.getCustomer() == null)
            .toList();
    }

    /**
     *  Get all the dynamicData where Trip is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<DynamicData> findAllWhereTripIsNull() {
        LOG.debug("Request to get all dynamicData where Trip is null");
        return StreamSupport.stream(dynamicDataRepository.findAll().spliterator(), false)
            .filter(dynamicData -> dynamicData.getTrip() == null)
            .toList();
    }

    /**
     *  Get all the dynamicData where Invoice is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<DynamicData> findAllWhereInvoiceIsNull() {
        LOG.debug("Request to get all dynamicData where Invoice is null");
        return StreamSupport.stream(dynamicDataRepository.findAll().spliterator(), false)
            .filter(dynamicData -> dynamicData.getInvoice() == null)
            .toList();
    }

    /**
     *  Get all the dynamicData where Payment is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<DynamicData> findAllWherePaymentIsNull() {
        LOG.debug("Request to get all dynamicData where Payment is null");
        return StreamSupport.stream(dynamicDataRepository.findAll().spliterator(), false)
            .filter(dynamicData -> dynamicData.getPayment() == null)
            .toList();
    }

    /**
     *  Get all the dynamicData where InvoiceItem is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<DynamicData> findAllWhereInvoiceItemIsNull() {
        LOG.debug("Request to get all dynamicData where InvoiceItem is null");
        return StreamSupport.stream(dynamicDataRepository.findAll().spliterator(), false)
            .filter(dynamicData -> dynamicData.getInvoiceItem() == null)
            .toList();
    }

    /**
     *  Get all the dynamicData where ProductItem is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<DynamicData> findAllWhereProductItemIsNull() {
        LOG.debug("Request to get all dynamicData where ProductItem is null");
        return StreamSupport.stream(dynamicDataRepository.findAll().spliterator(), false)
            .filter(dynamicData -> dynamicData.getProductItem() == null)
            .toList();
    }

    /**
     *  Get all the dynamicData where AccountingProfile is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<DynamicData> findAllWhereAccountingProfileIsNull() {
        LOG.debug("Request to get all dynamicData where AccountingProfile is null");
        return StreamSupport.stream(dynamicDataRepository.findAll().spliterator(), false)
            .filter(dynamicData -> dynamicData.getAccountingProfile() == null)
            .toList();
    }

    /**
     *  Get all the dynamicData where Transaction is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<DynamicData> findAllWhereTransactionIsNull() {
        LOG.debug("Request to get all dynamicData where Transaction is null");
        return StreamSupport.stream(dynamicDataRepository.findAll().spliterator(), false)
            .filter(dynamicData -> dynamicData.getTransaction() == null)
            .toList();
    }

    /**
     *  Get all the dynamicData where TripStop is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<DynamicData> findAllWhereTripStopIsNull() {
        LOG.debug("Request to get all dynamicData where TripStop is null");
        return StreamSupport.stream(dynamicDataRepository.findAll().spliterator(), false)
            .filter(dynamicData -> dynamicData.getTripStop() == null)
            .toList();
    }

    /**
     *  Get all the dynamicData where Equipment is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<DynamicData> findAllWhereEquipmentIsNull() {
        LOG.debug("Request to get all dynamicData where Equipment is null");
        return StreamSupport.stream(dynamicDataRepository.findAll().spliterator(), false)
            .filter(dynamicData -> dynamicData.getEquipment() == null)
            .toList();
    }

    /**
     *  Get all the dynamicData where Insurance is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<DynamicData> findAllWhereInsuranceIsNull() {
        LOG.debug("Request to get all dynamicData where Insurance is null");
        return StreamSupport.stream(dynamicDataRepository.findAll().spliterator(), false)
            .filter(dynamicData -> dynamicData.getInsurance() == null)
            .toList();
    }

    /**
     *  Get all the dynamicData where ContactList is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<DynamicData> findAllWhereContactListIsNull() {
        LOG.debug("Request to get all dynamicData where ContactList is null");
        return StreamSupport.stream(dynamicDataRepository.findAll().spliterator(), false)
            .filter(dynamicData -> dynamicData.getContactList() == null)
            .toList();
    }

    /**
     *  Get all the dynamicData where Contact is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<DynamicData> findAllWhereContactIsNull() {
        LOG.debug("Request to get all dynamicData where Contact is null");
        return StreamSupport.stream(dynamicDataRepository.findAll().spliterator(), false)
            .filter(dynamicData -> dynamicData.getContact() == null)
            .toList();
    }

    /**
     *  Get all the dynamicData where Driver is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<DynamicData> findAllWhereDriverIsNull() {
        LOG.debug("Request to get all dynamicData where Driver is null");
        return StreamSupport.stream(dynamicDataRepository.findAll().spliterator(), false)
            .filter(dynamicData -> dynamicData.getDriver() == null)
            .toList();
    }

    /**
     *  Get all the dynamicData where Carrier is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<DynamicData> findAllWhereCarrierIsNull() {
        LOG.debug("Request to get all dynamicData where Carrier is null");
        return StreamSupport.stream(dynamicDataRepository.findAll().spliterator(), false)
            .filter(dynamicData -> dynamicData.getCarrier() == null)
            .toList();
    }

    /**
     *  Get all the dynamicData where Location is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<DynamicData> findAllWhereLocationIsNull() {
        LOG.debug("Request to get all dynamicData where Location is null");
        return StreamSupport.stream(dynamicDataRepository.findAll().spliterator(), false)
            .filter(dynamicData -> dynamicData.getLocation() == null)
            .toList();
    }

    /**
     *  Get all the dynamicData where Shipper is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<DynamicData> findAllWhereShipperIsNull() {
        LOG.debug("Request to get all dynamicData where Shipper is null");
        return StreamSupport.stream(dynamicDataRepository.findAll().spliterator(), false)
            .filter(dynamicData -> dynamicData.getShipper() == null)
            .toList();
    }

    /**
     *  Get all the dynamicData where Consignee is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<DynamicData> findAllWhereConsigneeIsNull() {
        LOG.debug("Request to get all dynamicData where Consignee is null");
        return StreamSupport.stream(dynamicDataRepository.findAll().spliterator(), false)
            .filter(dynamicData -> dynamicData.getConsignee() == null)
            .toList();
    }

    /**
     *  Get all the dynamicData where Report is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<DynamicData> findAllWhereReportIsNull() {
        LOG.debug("Request to get all dynamicData where Report is null");
        return StreamSupport.stream(dynamicDataRepository.findAll().spliterator(), false)
            .filter(dynamicData -> dynamicData.getReport() == null)
            .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DynamicData> findOne(Long id) {
        LOG.debug("Request to get DynamicData : {}", id);
        return dynamicDataRepository.findById(id);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete DynamicData : {}", id);
        dynamicDataRepository.deleteById(id);
    }
}
