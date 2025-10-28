package com.jio.tmsapp.web.rest;

import com.jio.tmsapp.domain.DynamicObject;
import com.jio.tmsapp.repository.DynamicObjectRepository;
import com.jio.tmsapp.service.DynamicObjectService;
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
 * REST controller for managing {@link com.jio.tmsapp.domain.DynamicObject}.
 */
@RestController
@RequestMapping("/api/dynamic-objects")
public class DynamicObjectResource {

    private static final Logger LOG = LoggerFactory.getLogger(DynamicObjectResource.class);

    private static final String ENTITY_NAME = "dynamicObject";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final DynamicObjectService dynamicObjectService;

    private final DynamicObjectRepository dynamicObjectRepository;

    public DynamicObjectResource(DynamicObjectService dynamicObjectService, DynamicObjectRepository dynamicObjectRepository) {
        this.dynamicObjectService = dynamicObjectService;
        this.dynamicObjectRepository = dynamicObjectRepository;
    }

    /**
     * {@code POST  /dynamic-objects} : Create a new dynamicObject.
     *
     * @param dynamicObject the dynamicObject to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new dynamicObject, or with status {@code 400 (Bad Request)} if the dynamicObject has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<DynamicObject> createDynamicObject(@RequestBody DynamicObject dynamicObject) throws URISyntaxException {
        LOG.debug("REST request to save DynamicObject : {}", dynamicObject);
        if (dynamicObject.getId() != null) {
            throw new BadRequestAlertException("A new dynamicObject cannot already have an ID", ENTITY_NAME, "idexists");
        }
        dynamicObject = dynamicObjectService.save(dynamicObject);
        return ResponseEntity.created(new URI("/api/dynamic-objects/" + dynamicObject.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, dynamicObject.getId().toString()))
            .body(dynamicObject);
    }

    /**
     * {@code PUT  /dynamic-objects/:id} : Updates an existing dynamicObject.
     *
     * @param id the id of the dynamicObject to save.
     * @param dynamicObject the dynamicObject to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated dynamicObject,
     * or with status {@code 400 (Bad Request)} if the dynamicObject is not valid,
     * or with status {@code 500 (Internal Server Error)} if the dynamicObject couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<DynamicObject> updateDynamicObject(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody DynamicObject dynamicObject
    ) throws URISyntaxException {
        LOG.debug("REST request to update DynamicObject : {}, {}", id, dynamicObject);
        if (dynamicObject.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, dynamicObject.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!dynamicObjectRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        dynamicObject = dynamicObjectService.update(dynamicObject);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, dynamicObject.getId().toString()))
            .body(dynamicObject);
    }

    /**
     * {@code PATCH  /dynamic-objects/:id} : Partial updates given fields of an existing dynamicObject, field will ignore if it is null
     *
     * @param id the id of the dynamicObject to save.
     * @param dynamicObject the dynamicObject to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated dynamicObject,
     * or with status {@code 400 (Bad Request)} if the dynamicObject is not valid,
     * or with status {@code 404 (Not Found)} if the dynamicObject is not found,
     * or with status {@code 500 (Internal Server Error)} if the dynamicObject couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<DynamicObject> partialUpdateDynamicObject(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody DynamicObject dynamicObject
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update DynamicObject partially : {}, {}", id, dynamicObject);
        if (dynamicObject.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, dynamicObject.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!dynamicObjectRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<DynamicObject> result = dynamicObjectService.partialUpdate(dynamicObject);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, dynamicObject.getId().toString())
        );
    }

    /**
     * {@code GET  /dynamic-objects} : get all the dynamicObjects.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of dynamicObjects in body.
     */
    @GetMapping("")
    public List<DynamicObject> getAllDynamicObjects() {
        LOG.debug("REST request to get all DynamicObjects");
        return dynamicObjectService.findAll();
    }

    /**
     * {@code GET  /dynamic-objects/:id} : get the "id" dynamicObject.
     *
     * @param id the id of the dynamicObject to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the dynamicObject, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<DynamicObject> getDynamicObject(@PathVariable("id") Long id) {
        LOG.debug("REST request to get DynamicObject : {}", id);
        Optional<DynamicObject> dynamicObject = dynamicObjectService.findOne(id);
        return ResponseUtil.wrapOrNotFound(dynamicObject);
    }

    /**
     * {@code DELETE  /dynamic-objects/:id} : delete the "id" dynamicObject.
     *
     * @param id the id of the dynamicObject to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDynamicObject(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete DynamicObject : {}", id);
        dynamicObjectService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
