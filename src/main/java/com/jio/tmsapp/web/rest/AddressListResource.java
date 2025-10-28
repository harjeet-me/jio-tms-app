package com.jio.tmsapp.web.rest;

import com.jio.tmsapp.domain.AddressList;
import com.jio.tmsapp.repository.AddressListRepository;
import com.jio.tmsapp.service.AddressListService;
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
 * REST controller for managing {@link com.jio.tmsapp.domain.AddressList}.
 */
@RestController
@RequestMapping("/api/address-lists")
public class AddressListResource {

    private static final Logger LOG = LoggerFactory.getLogger(AddressListResource.class);

    private static final String ENTITY_NAME = "addressList";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final AddressListService addressListService;

    private final AddressListRepository addressListRepository;

    public AddressListResource(AddressListService addressListService, AddressListRepository addressListRepository) {
        this.addressListService = addressListService;
        this.addressListRepository = addressListRepository;
    }

    /**
     * {@code POST  /address-lists} : Create a new addressList.
     *
     * @param addressList the addressList to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new addressList, or with status {@code 400 (Bad Request)} if the addressList has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<AddressList> createAddressList(@RequestBody AddressList addressList) throws URISyntaxException {
        LOG.debug("REST request to save AddressList : {}", addressList);
        if (addressList.getId() != null) {
            throw new BadRequestAlertException("A new addressList cannot already have an ID", ENTITY_NAME, "idexists");
        }
        addressList = addressListService.save(addressList);
        return ResponseEntity.created(new URI("/api/address-lists/" + addressList.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, addressList.getId().toString()))
            .body(addressList);
    }

    /**
     * {@code GET  /address-lists} : get all the addressLists.
     *
     * @param filter the filter of the request.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of addressLists in body.
     */
    @GetMapping("")
    public List<AddressList> getAllAddressLists(@RequestParam(name = "filter", required = false) String filter) {
        if ("customer-is-null".equals(filter)) {
            LOG.debug("REST request to get all AddressLists where customer is null");
            return addressListService.findAllWhereCustomerIsNull();
        }

        if ("carrier-is-null".equals(filter)) {
            LOG.debug("REST request to get all AddressLists where carrier is null");
            return addressListService.findAllWhereCarrierIsNull();
        }
        LOG.debug("REST request to get all AddressLists");
        return addressListService.findAll();
    }

    /**
     * {@code GET  /address-lists/:id} : get the "id" addressList.
     *
     * @param id the id of the addressList to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the addressList, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<AddressList> getAddressList(@PathVariable("id") Long id) {
        LOG.debug("REST request to get AddressList : {}", id);
        Optional<AddressList> addressList = addressListService.findOne(id);
        return ResponseUtil.wrapOrNotFound(addressList);
    }

    /**
     * {@code DELETE  /address-lists/:id} : delete the "id" addressList.
     *
     * @param id the id of the addressList to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAddressList(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete AddressList : {}", id);
        addressListService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
