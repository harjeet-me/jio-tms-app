package com.jio.tmsapp.service;

import com.jio.tmsapp.domain.DynamicData;
import java.util.List;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.jio.tmsapp.domain.DynamicData}.
 */
public interface DynamicDataService {
    /**
     * Save a dynamicData.
     *
     * @param dynamicData the entity to save.
     * @return the persisted entity.
     */
    DynamicData save(DynamicData dynamicData);

    /**
     * Updates a dynamicData.
     *
     * @param dynamicData the entity to update.
     * @return the persisted entity.
     */
    DynamicData update(DynamicData dynamicData);

    /**
     * Partially updates a dynamicData.
     *
     * @param dynamicData the entity to update partially.
     * @return the persisted entity.
     */
    Optional<DynamicData> partialUpdate(DynamicData dynamicData);

    /**
     * Get all the dynamicData.
     *
     * @return the list of entities.
     */
    List<DynamicData> findAll();

    /**
     * Get all the DynamicData where FileEnvelope is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<DynamicData> findAllWhereFileEnvelopeIsNull();
    /**
     * Get all the DynamicData where FileSystem is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<DynamicData> findAllWhereFileSystemIsNull();
    /**
     * Get all the DynamicData where Email is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<DynamicData> findAllWhereEmailIsNull();
    /**
     * Get all the DynamicData where Conversation is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<DynamicData> findAllWhereConversationIsNull();
    /**
     * Get all the DynamicData where CompanyProfile is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<DynamicData> findAllWhereCompanyProfileIsNull();
    /**
     * Get all the DynamicData where Customer is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<DynamicData> findAllWhereCustomerIsNull();
    /**
     * Get all the DynamicData where Trip is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<DynamicData> findAllWhereTripIsNull();
    /**
     * Get all the DynamicData where Invoice is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<DynamicData> findAllWhereInvoiceIsNull();
    /**
     * Get all the DynamicData where Payment is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<DynamicData> findAllWherePaymentIsNull();
    /**
     * Get all the DynamicData where InvoiceItem is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<DynamicData> findAllWhereInvoiceItemIsNull();
    /**
     * Get all the DynamicData where ProductItem is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<DynamicData> findAllWhereProductItemIsNull();
    /**
     * Get all the DynamicData where AccountingProfile is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<DynamicData> findAllWhereAccountingProfileIsNull();
    /**
     * Get all the DynamicData where Transaction is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<DynamicData> findAllWhereTransactionIsNull();
    /**
     * Get all the DynamicData where TripStop is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<DynamicData> findAllWhereTripStopIsNull();
    /**
     * Get all the DynamicData where Equipment is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<DynamicData> findAllWhereEquipmentIsNull();
    /**
     * Get all the DynamicData where Insurance is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<DynamicData> findAllWhereInsuranceIsNull();
    /**
     * Get all the DynamicData where ContactList is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<DynamicData> findAllWhereContactListIsNull();
    /**
     * Get all the DynamicData where Contact is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<DynamicData> findAllWhereContactIsNull();
    /**
     * Get all the DynamicData where Driver is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<DynamicData> findAllWhereDriverIsNull();
    /**
     * Get all the DynamicData where Carrier is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<DynamicData> findAllWhereCarrierIsNull();
    /**
     * Get all the DynamicData where Location is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<DynamicData> findAllWhereLocationIsNull();
    /**
     * Get all the DynamicData where Shipper is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<DynamicData> findAllWhereShipperIsNull();
    /**
     * Get all the DynamicData where Consignee is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<DynamicData> findAllWhereConsigneeIsNull();
    /**
     * Get all the DynamicData where Report is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<DynamicData> findAllWhereReportIsNull();

    /**
     * Get the "id" dynamicData.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<DynamicData> findOne(Long id);

    /**
     * Delete the "id" dynamicData.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
