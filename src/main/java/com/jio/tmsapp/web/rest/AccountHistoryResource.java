package com.jio.tmsapp.web.rest;

import com.jio.tmsapp.domain.AccountHistory;
import com.jio.tmsapp.repository.AccountHistoryRepository;
import com.jio.tmsapp.service.AccountHistoryService;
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
 * REST controller for managing {@link com.jio.tmsapp.domain.AccountHistory}.
 */
@RestController
@RequestMapping("/api/account-histories")
public class AccountHistoryResource {

    private static final Logger LOG = LoggerFactory.getLogger(AccountHistoryResource.class);

    private static final String ENTITY_NAME = "accountHistory";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final AccountHistoryService accountHistoryService;

    private final AccountHistoryRepository accountHistoryRepository;

    public AccountHistoryResource(AccountHistoryService accountHistoryService, AccountHistoryRepository accountHistoryRepository) {
        this.accountHistoryService = accountHistoryService;
        this.accountHistoryRepository = accountHistoryRepository;
    }

    /**
     * {@code POST  /account-histories} : Create a new accountHistory.
     *
     * @param accountHistory the accountHistory to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new accountHistory, or with status {@code 400 (Bad Request)} if the accountHistory has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<AccountHistory> createAccountHistory(@RequestBody AccountHistory accountHistory) throws URISyntaxException {
        LOG.debug("REST request to save AccountHistory : {}", accountHistory);
        if (accountHistory.getId() != null) {
            throw new BadRequestAlertException("A new accountHistory cannot already have an ID", ENTITY_NAME, "idexists");
        }
        accountHistory = accountHistoryService.save(accountHistory);
        return ResponseEntity.created(new URI("/api/account-histories/" + accountHistory.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, accountHistory.getId().toString()))
            .body(accountHistory);
    }

    /**
     * {@code PUT  /account-histories/:id} : Updates an existing accountHistory.
     *
     * @param id the id of the accountHistory to save.
     * @param accountHistory the accountHistory to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated accountHistory,
     * or with status {@code 400 (Bad Request)} if the accountHistory is not valid,
     * or with status {@code 500 (Internal Server Error)} if the accountHistory couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<AccountHistory> updateAccountHistory(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody AccountHistory accountHistory
    ) throws URISyntaxException {
        LOG.debug("REST request to update AccountHistory : {}, {}", id, accountHistory);
        if (accountHistory.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, accountHistory.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!accountHistoryRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        accountHistory = accountHistoryService.update(accountHistory);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, accountHistory.getId().toString()))
            .body(accountHistory);
    }

    /**
     * {@code PATCH  /account-histories/:id} : Partial updates given fields of an existing accountHistory, field will ignore if it is null
     *
     * @param id the id of the accountHistory to save.
     * @param accountHistory the accountHistory to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated accountHistory,
     * or with status {@code 400 (Bad Request)} if the accountHistory is not valid,
     * or with status {@code 404 (Not Found)} if the accountHistory is not found,
     * or with status {@code 500 (Internal Server Error)} if the accountHistory couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<AccountHistory> partialUpdateAccountHistory(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody AccountHistory accountHistory
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update AccountHistory partially : {}, {}", id, accountHistory);
        if (accountHistory.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, accountHistory.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!accountHistoryRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<AccountHistory> result = accountHistoryService.partialUpdate(accountHistory);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, accountHistory.getId().toString())
        );
    }

    /**
     * {@code GET  /account-histories} : get all the accountHistories.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of accountHistories in body.
     */
    @GetMapping("")
    public List<AccountHistory> getAllAccountHistories() {
        LOG.debug("REST request to get all AccountHistories");
        return accountHistoryService.findAll();
    }

    /**
     * {@code GET  /account-histories/:id} : get the "id" accountHistory.
     *
     * @param id the id of the accountHistory to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the accountHistory, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<AccountHistory> getAccountHistory(@PathVariable("id") Long id) {
        LOG.debug("REST request to get AccountHistory : {}", id);
        Optional<AccountHistory> accountHistory = accountHistoryService.findOne(id);
        return ResponseUtil.wrapOrNotFound(accountHistory);
    }

    /**
     * {@code DELETE  /account-histories/:id} : delete the "id" accountHistory.
     *
     * @param id the id of the accountHistory to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAccountHistory(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete AccountHistory : {}", id);
        accountHistoryService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
