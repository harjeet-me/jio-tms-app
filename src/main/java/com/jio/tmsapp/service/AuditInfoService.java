package com.jio.tmsapp.service;

import com.jio.tmsapp.domain.AuditInfo;
import java.util.List;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.jio.tmsapp.domain.AuditInfo}.
 */
public interface AuditInfoService {
    /**
     * Save a auditInfo.
     *
     * @param auditInfo the entity to save.
     * @return the persisted entity.
     */
    AuditInfo save(AuditInfo auditInfo);

    /**
     * Updates a auditInfo.
     *
     * @param auditInfo the entity to update.
     * @return the persisted entity.
     */
    AuditInfo update(AuditInfo auditInfo);

    /**
     * Partially updates a auditInfo.
     *
     * @param auditInfo the entity to update partially.
     * @return the persisted entity.
     */
    Optional<AuditInfo> partialUpdate(AuditInfo auditInfo);

    /**
     * Get all the auditInfos.
     *
     * @return the list of entities.
     */
    List<AuditInfo> findAll();

    /**
     * Get all the AuditInfo where FileEnvelope is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<AuditInfo> findAllWhereFileEnvelopeIsNull();
    /**
     * Get all the AuditInfo where FileSystem is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<AuditInfo> findAllWhereFileSystemIsNull();
    /**
     * Get all the AuditInfo where Email is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<AuditInfo> findAllWhereEmailIsNull();
    /**
     * Get all the AuditInfo where Conversation is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<AuditInfo> findAllWhereConversationIsNull();
    /**
     * Get all the AuditInfo where Message is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<AuditInfo> findAllWhereMessageIsNull();
    /**
     * Get all the AuditInfo where DynamicData is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<AuditInfo> findAllWhereDynamicDataIsNull();
    /**
     * Get all the AuditInfo where CompanyProfile is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<AuditInfo> findAllWhereCompanyProfileIsNull();
    /**
     * Get all the AuditInfo where Customer is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<AuditInfo> findAllWhereCustomerIsNull();
    /**
     * Get all the AuditInfo where Trip is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<AuditInfo> findAllWhereTripIsNull();
    /**
     * Get all the AuditInfo where Invoice is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<AuditInfo> findAllWhereInvoiceIsNull();
    /**
     * Get all the AuditInfo where Payment is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<AuditInfo> findAllWherePaymentIsNull();
    /**
     * Get all the AuditInfo where InvoiceItem is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<AuditInfo> findAllWhereInvoiceItemIsNull();
    /**
     * Get all the AuditInfo where ProductItem is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<AuditInfo> findAllWhereProductItemIsNull();
    /**
     * Get all the AuditInfo where AccountingProfile is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<AuditInfo> findAllWhereAccountingProfileIsNull();
    /**
     * Get all the AuditInfo where Transaction is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<AuditInfo> findAllWhereTransactionIsNull();
    /**
     * Get all the AuditInfo where TripStop is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<AuditInfo> findAllWhereTripStopIsNull();
    /**
     * Get all the AuditInfo where Equipment is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<AuditInfo> findAllWhereEquipmentIsNull();
    /**
     * Get all the AuditInfo where Insurance is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<AuditInfo> findAllWhereInsuranceIsNull();
    /**
     * Get all the AuditInfo where ContactList is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<AuditInfo> findAllWhereContactListIsNull();
    /**
     * Get all the AuditInfo where Contact is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<AuditInfo> findAllWhereContactIsNull();
    /**
     * Get all the AuditInfo where Driver is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<AuditInfo> findAllWhereDriverIsNull();
    /**
     * Get all the AuditInfo where Carrier is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<AuditInfo> findAllWhereCarrierIsNull();
    /**
     * Get all the AuditInfo where Location is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<AuditInfo> findAllWhereLocationIsNull();
    /**
     * Get all the AuditInfo where Shipper is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<AuditInfo> findAllWhereShipperIsNull();
    /**
     * Get all the AuditInfo where Consignee is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<AuditInfo> findAllWhereConsigneeIsNull();
    /**
     * Get all the AuditInfo where Report is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<AuditInfo> findAllWhereReportIsNull();

    /**
     * Get the "id" auditInfo.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<AuditInfo> findOne(Long id);

    /**
     * Delete the "id" auditInfo.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
