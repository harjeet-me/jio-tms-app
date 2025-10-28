package com.jio.tmsapp.web.rest;

import com.jio.tmsapp.domain.PaymentList;
import com.jio.tmsapp.repository.PaymentListRepository;
import com.jio.tmsapp.service.PaymentListService;
import com.jio.tmsapp.web.rest.errors.BadRequestAlertException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.jio.tmsapp.domain.PaymentList}.
 */
@RestController
@RequestMapping("/api/payment-lists")
public class PaymentListResource {

    private static final Logger LOG = LoggerFactory.getLogger(PaymentListResource.class);

    private static final String ENTITY_NAME = "paymentList";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final PaymentListService paymentListService;

    private final PaymentListRepository paymentListRepository;

    public PaymentListResource(PaymentListService paymentListService, PaymentListRepository paymentListRepository) {
        this.paymentListService = paymentListService;
        this.paymentListRepository = paymentListRepository;
    }

    /**
     * {@code POST  /payment-lists} : Create a new paymentList.
     *
     * @param paymentList the paymentList to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new paymentList, or with status {@code 400 (Bad Request)} if the paymentList has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<PaymentList> createPaymentList(@RequestBody PaymentList paymentList) throws URISyntaxException {
        LOG.debug("REST request to save PaymentList : {}", paymentList);
        if (paymentList.getId() != null) {
            throw new BadRequestAlertException("A new paymentList cannot already have an ID", ENTITY_NAME, "idexists");
        }
        paymentList = paymentListService.save(paymentList);
        return ResponseEntity.created(new URI("/api/payment-lists/" + paymentList.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, paymentList.getId().toString()))
            .body(paymentList);
    }

    /**
     * {@code GET  /payment-lists} : get all the paymentLists.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of paymentLists in body.
     */
    @GetMapping("")
    public List<PaymentList> getAllPaymentLists() {
        LOG.debug("REST request to get all PaymentLists");
        return paymentListService.findAll();
    }

    /**
     * {@code GET  /payment-lists/:id} : get the "id" paymentList.
     *
     * @param id the id of the paymentList to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the paymentList, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<PaymentList> getPaymentList(@PathVariable("id") Long id) {
        LOG.debug("REST request to get PaymentList : {}", id);
        Optional<PaymentList> paymentList = paymentListService.findOne(id);
        return ResponseUtil.wrapOrNotFound(paymentList);
    }

    /**
     * {@code DELETE  /payment-lists/:id} : delete the "id" paymentList.
     *
     * @param id the id of the paymentList to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePaymentList(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete PaymentList : {}", id);
        paymentListService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
