package com.jio.tmsapp.web.rest;

import com.jio.tmsapp.domain.AuditInfo;
import com.jio.tmsapp.repository.AuditInfoRepository;
import com.jio.tmsapp.service.AuditInfoService;
import com.jio.tmsapp.web.rest.errors.BadRequestAlertException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.jio.tmsapp.domain.AuditInfo}.
 */
@RestController
@RequestMapping("/api/audit-infos")
public class AuditInfoResource {

    private static final Logger LOG = LoggerFactory.getLogger(AuditInfoResource.class);

    private static final String ENTITY_NAME = "auditInfo";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final AuditInfoService auditInfoService;

    private final AuditInfoRepository auditInfoRepository;

    public AuditInfoResource(AuditInfoService auditInfoService, AuditInfoRepository auditInfoRepository) {
        this.auditInfoService = auditInfoService;
        this.auditInfoRepository = auditInfoRepository;
    }

    /**
     * {@code POST  /audit-infos} : Create a new auditInfo.
     *
     * @param auditInfo the auditInfo to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new auditInfo, or with status {@code 400 (Bad Request)} if the auditInfo has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<AuditInfo> createAuditInfo(@RequestBody AuditInfo auditInfo) throws URISyntaxException {
        LOG.debug("REST request to save AuditInfo : {}", auditInfo);
        if (auditInfo.getId() != null) {
            throw new BadRequestAlertException("A new auditInfo cannot already have an ID", ENTITY_NAME, "idexists");
        }
        auditInfo = auditInfoService.save(auditInfo);
        return ResponseEntity.created(new URI("/api/audit-infos/" + auditInfo.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, auditInfo.getId().toString()))
            .body(auditInfo);
    }

    /**
     * {@code PUT  /audit-infos/:id} : Updates an existing auditInfo.
     *
     * @param id the id of the auditInfo to save.
     * @param auditInfo the auditInfo to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated auditInfo,
     * or with status {@code 400 (Bad Request)} if the auditInfo is not valid,
     * or with status {@code 500 (Internal Server Error)} if the auditInfo couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<AuditInfo> updateAuditInfo(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody AuditInfo auditInfo
    ) throws URISyntaxException {
        LOG.debug("REST request to update AuditInfo : {}, {}", id, auditInfo);
        if (auditInfo.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, auditInfo.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!auditInfoRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        auditInfo = auditInfoService.update(auditInfo);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, auditInfo.getId().toString()))
            .body(auditInfo);
    }

    /**
     * {@code PATCH  /audit-infos/:id} : Partial updates given fields of an existing auditInfo, field will ignore if it is null
     *
     * @param id the id of the auditInfo to save.
     * @param auditInfo the auditInfo to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated auditInfo,
     * or with status {@code 400 (Bad Request)} if the auditInfo is not valid,
     * or with status {@code 404 (Not Found)} if the auditInfo is not found,
     * or with status {@code 500 (Internal Server Error)} if the auditInfo couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<AuditInfo> partialUpdateAuditInfo(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody AuditInfo auditInfo
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update AuditInfo partially : {}, {}", id, auditInfo);
        if (auditInfo.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, auditInfo.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!auditInfoRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<AuditInfo> result = auditInfoService.partialUpdate(auditInfo);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, auditInfo.getId().toString())
        );
    }

    /**
     * {@code GET  /audit-infos} : get all the auditInfos.
     *
     * @param filter the filter of the request.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of auditInfos in body.
     */
    @GetMapping("")
    public List<AuditInfo> getAllAuditInfos(@RequestParam(name = "filter", required = false) String filter) {
        if ("fileenvelope-is-null".equals(filter)) {
            LOG.debug("REST request to get all AuditInfos where fileEnvelope is null");
            return auditInfoService.findAllWhereFileEnvelopeIsNull();
        }

        if ("filesystem-is-null".equals(filter)) {
            LOG.debug("REST request to get all AuditInfos where fileSystem is null");
            return auditInfoService.findAllWhereFileSystemIsNull();
        }

        if ("email-is-null".equals(filter)) {
            LOG.debug("REST request to get all AuditInfos where email is null");
            return auditInfoService.findAllWhereEmailIsNull();
        }

        if ("conversation-is-null".equals(filter)) {
            LOG.debug("REST request to get all AuditInfos where conversation is null");
            return auditInfoService.findAllWhereConversationIsNull();
        }

        if ("message-is-null".equals(filter)) {
            LOG.debug("REST request to get all AuditInfos where message is null");
            return auditInfoService.findAllWhereMessageIsNull();
        }

        if ("dynamicdata-is-null".equals(filter)) {
            LOG.debug("REST request to get all AuditInfos where dynamicData is null");
            return auditInfoService.findAllWhereDynamicDataIsNull();
        }

        if ("companyprofile-is-null".equals(filter)) {
            LOG.debug("REST request to get all AuditInfos where companyProfile is null");
            return auditInfoService.findAllWhereCompanyProfileIsNull();
        }

        if ("customer-is-null".equals(filter)) {
            LOG.debug("REST request to get all AuditInfos where customer is null");
            return auditInfoService.findAllWhereCustomerIsNull();
        }

        if ("trip-is-null".equals(filter)) {
            LOG.debug("REST request to get all AuditInfos where trip is null");
            return auditInfoService.findAllWhereTripIsNull();
        }

        if ("invoice-is-null".equals(filter)) {
            LOG.debug("REST request to get all AuditInfos where invoice is null");
            return auditInfoService.findAllWhereInvoiceIsNull();
        }

        if ("payment-is-null".equals(filter)) {
            LOG.debug("REST request to get all AuditInfos where payment is null");
            return auditInfoService.findAllWherePaymentIsNull();
        }

        if ("invoiceitem-is-null".equals(filter)) {
            LOG.debug("REST request to get all AuditInfos where invoiceItem is null");
            return auditInfoService.findAllWhereInvoiceItemIsNull();
        }

        if ("productitem-is-null".equals(filter)) {
            LOG.debug("REST request to get all AuditInfos where productItem is null");
            return auditInfoService.findAllWhereProductItemIsNull();
        }

        if ("accountingprofile-is-null".equals(filter)) {
            LOG.debug("REST request to get all AuditInfos where accountingProfile is null");
            return auditInfoService.findAllWhereAccountingProfileIsNull();
        }

        if ("transaction-is-null".equals(filter)) {
            LOG.debug("REST request to get all AuditInfos where transaction is null");
            return auditInfoService.findAllWhereTransactionIsNull();
        }

        if ("tripstop-is-null".equals(filter)) {
            LOG.debug("REST request to get all AuditInfos where tripStop is null");
            return auditInfoService.findAllWhereTripStopIsNull();
        }

        if ("equipment-is-null".equals(filter)) {
            LOG.debug("REST request to get all AuditInfos where equipment is null");
            return auditInfoService.findAllWhereEquipmentIsNull();
        }

        if ("insurance-is-null".equals(filter)) {
            LOG.debug("REST request to get all AuditInfos where insurance is null");
            return auditInfoService.findAllWhereInsuranceIsNull();
        }

        if ("contactlist-is-null".equals(filter)) {
            LOG.debug("REST request to get all AuditInfos where contactList is null");
            return auditInfoService.findAllWhereContactListIsNull();
        }

        if ("contact-is-null".equals(filter)) {
            LOG.debug("REST request to get all AuditInfos where contact is null");
            return auditInfoService.findAllWhereContactIsNull();
        }

        if ("driver-is-null".equals(filter)) {
            LOG.debug("REST request to get all AuditInfos where driver is null");
            return auditInfoService.findAllWhereDriverIsNull();
        }

        if ("carrier-is-null".equals(filter)) {
            LOG.debug("REST request to get all AuditInfos where carrier is null");
            return auditInfoService.findAllWhereCarrierIsNull();
        }

        if ("location-is-null".equals(filter)) {
            LOG.debug("REST request to get all AuditInfos where location is null");
            return auditInfoService.findAllWhereLocationIsNull();
        }

        if ("shipper-is-null".equals(filter)) {
            LOG.debug("REST request to get all AuditInfos where shipper is null");
            return auditInfoService.findAllWhereShipperIsNull();
        }

        if ("consignee-is-null".equals(filter)) {
            LOG.debug("REST request to get all AuditInfos where consignee is null");
            return auditInfoService.findAllWhereConsigneeIsNull();
        }

        if ("report-is-null".equals(filter)) {
            LOG.debug("REST request to get all AuditInfos where report is null");
            return auditInfoService.findAllWhereReportIsNull();
        }
        LOG.debug("REST request to get all AuditInfos");
        return auditInfoService.findAll();
    }

    /**
     * {@code GET  /audit-infos/:id} : get the "id" auditInfo.
     *
     * @param id the id of the auditInfo to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the auditInfo, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<AuditInfo> getAuditInfo(@PathVariable("id") Long id) {
        LOG.debug("REST request to get AuditInfo : {}", id);
        Optional<AuditInfo> auditInfo = auditInfoService.findOne(id);
        return ResponseUtil.wrapOrNotFound(auditInfo);
    }

    /**
     * {@code DELETE  /audit-infos/:id} : delete the "id" auditInfo.
     *
     * @param id the id of the auditInfo to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAuditInfo(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete AuditInfo : {}", id);
        auditInfoService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
