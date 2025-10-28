package com.jio.tmsapp.web.rest;

import com.jio.tmsapp.domain.AccountingProfile;
import com.jio.tmsapp.repository.AccountingProfileRepository;
import com.jio.tmsapp.service.AccountingProfileService;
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
 * REST controller for managing {@link com.jio.tmsapp.domain.AccountingProfile}.
 */
@RestController
@RequestMapping("/api/accounting-profiles")
public class AccountingProfileResource {

    private static final Logger LOG = LoggerFactory.getLogger(AccountingProfileResource.class);

    private static final String ENTITY_NAME = "accountingProfile";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final AccountingProfileService accountingProfileService;

    private final AccountingProfileRepository accountingProfileRepository;

    public AccountingProfileResource(
        AccountingProfileService accountingProfileService,
        AccountingProfileRepository accountingProfileRepository
    ) {
        this.accountingProfileService = accountingProfileService;
        this.accountingProfileRepository = accountingProfileRepository;
    }

    /**
     * {@code POST  /accounting-profiles} : Create a new accountingProfile.
     *
     * @param accountingProfile the accountingProfile to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new accountingProfile, or with status {@code 400 (Bad Request)} if the accountingProfile has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<AccountingProfile> createAccountingProfile(@RequestBody AccountingProfile accountingProfile)
        throws URISyntaxException {
        LOG.debug("REST request to save AccountingProfile : {}", accountingProfile);
        if (accountingProfile.getId() != null) {
            throw new BadRequestAlertException("A new accountingProfile cannot already have an ID", ENTITY_NAME, "idexists");
        }
        accountingProfile = accountingProfileService.save(accountingProfile);
        return ResponseEntity.created(new URI("/api/accounting-profiles/" + accountingProfile.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, accountingProfile.getId().toString()))
            .body(accountingProfile);
    }

    /**
     * {@code PUT  /accounting-profiles/:id} : Updates an existing accountingProfile.
     *
     * @param id the id of the accountingProfile to save.
     * @param accountingProfile the accountingProfile to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated accountingProfile,
     * or with status {@code 400 (Bad Request)} if the accountingProfile is not valid,
     * or with status {@code 500 (Internal Server Error)} if the accountingProfile couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<AccountingProfile> updateAccountingProfile(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody AccountingProfile accountingProfile
    ) throws URISyntaxException {
        LOG.debug("REST request to update AccountingProfile : {}, {}", id, accountingProfile);
        if (accountingProfile.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, accountingProfile.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!accountingProfileRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        accountingProfile = accountingProfileService.update(accountingProfile);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, accountingProfile.getId().toString()))
            .body(accountingProfile);
    }

    /**
     * {@code PATCH  /accounting-profiles/:id} : Partial updates given fields of an existing accountingProfile, field will ignore if it is null
     *
     * @param id the id of the accountingProfile to save.
     * @param accountingProfile the accountingProfile to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated accountingProfile,
     * or with status {@code 400 (Bad Request)} if the accountingProfile is not valid,
     * or with status {@code 404 (Not Found)} if the accountingProfile is not found,
     * or with status {@code 500 (Internal Server Error)} if the accountingProfile couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<AccountingProfile> partialUpdateAccountingProfile(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody AccountingProfile accountingProfile
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update AccountingProfile partially : {}, {}", id, accountingProfile);
        if (accountingProfile.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, accountingProfile.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!accountingProfileRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<AccountingProfile> result = accountingProfileService.partialUpdate(accountingProfile);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, accountingProfile.getId().toString())
        );
    }

    /**
     * {@code GET  /accounting-profiles} : get all the accountingProfiles.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of accountingProfiles in body.
     */
    @GetMapping("")
    public List<AccountingProfile> getAllAccountingProfiles() {
        LOG.debug("REST request to get all AccountingProfiles");
        return accountingProfileService.findAll();
    }

    /**
     * {@code GET  /accounting-profiles/:id} : get the "id" accountingProfile.
     *
     * @param id the id of the accountingProfile to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the accountingProfile, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<AccountingProfile> getAccountingProfile(@PathVariable("id") Long id) {
        LOG.debug("REST request to get AccountingProfile : {}", id);
        Optional<AccountingProfile> accountingProfile = accountingProfileService.findOne(id);
        return ResponseUtil.wrapOrNotFound(accountingProfile);
    }

    /**
     * {@code DELETE  /accounting-profiles/:id} : delete the "id" accountingProfile.
     *
     * @param id the id of the accountingProfile to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAccountingProfile(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete AccountingProfile : {}", id);
        accountingProfileService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
