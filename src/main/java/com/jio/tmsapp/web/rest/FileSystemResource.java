package com.jio.tmsapp.web.rest;

import com.jio.tmsapp.domain.FileSystem;
import com.jio.tmsapp.repository.FileSystemRepository;
import com.jio.tmsapp.service.FileSystemService;
import com.jio.tmsapp.web.rest.errors.BadRequestAlertException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.jio.tmsapp.domain.FileSystem}.
 */
@RestController
@RequestMapping("/api/file-systems")
public class FileSystemResource {

    private static final Logger LOG = LoggerFactory.getLogger(FileSystemResource.class);

    private static final String ENTITY_NAME = "fileSystem";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final FileSystemService fileSystemService;

    private final FileSystemRepository fileSystemRepository;

    public FileSystemResource(FileSystemService fileSystemService, FileSystemRepository fileSystemRepository) {
        this.fileSystemService = fileSystemService;
        this.fileSystemRepository = fileSystemRepository;
    }

    /**
     * {@code POST  /file-systems} : Create a new fileSystem.
     *
     * @param fileSystem the fileSystem to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new fileSystem, or with status {@code 400 (Bad Request)} if the fileSystem has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<FileSystem> createFileSystem(@RequestBody FileSystem fileSystem) throws URISyntaxException {
        LOG.debug("REST request to save FileSystem : {}", fileSystem);
        if (fileSystem.getId() != null) {
            throw new BadRequestAlertException("A new fileSystem cannot already have an ID", ENTITY_NAME, "idexists");
        }
        fileSystem = fileSystemService.save(fileSystem);
        return ResponseEntity.created(new URI("/api/file-systems/" + fileSystem.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, fileSystem.getId().toString()))
            .body(fileSystem);
    }

    /**
     * {@code PUT  /file-systems/:id} : Updates an existing fileSystem.
     *
     * @param id the id of the fileSystem to save.
     * @param fileSystem the fileSystem to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated fileSystem,
     * or with status {@code 400 (Bad Request)} if the fileSystem is not valid,
     * or with status {@code 500 (Internal Server Error)} if the fileSystem couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<FileSystem> updateFileSystem(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody FileSystem fileSystem
    ) throws URISyntaxException {
        LOG.debug("REST request to update FileSystem : {}, {}", id, fileSystem);
        if (fileSystem.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, fileSystem.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!fileSystemRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        fileSystem = fileSystemService.update(fileSystem);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, fileSystem.getId().toString()))
            .body(fileSystem);
    }

    /**
     * {@code PATCH  /file-systems/:id} : Partial updates given fields of an existing fileSystem, field will ignore if it is null
     *
     * @param id the id of the fileSystem to save.
     * @param fileSystem the fileSystem to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated fileSystem,
     * or with status {@code 400 (Bad Request)} if the fileSystem is not valid,
     * or with status {@code 404 (Not Found)} if the fileSystem is not found,
     * or with status {@code 500 (Internal Server Error)} if the fileSystem couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<FileSystem> partialUpdateFileSystem(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody FileSystem fileSystem
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update FileSystem partially : {}, {}", id, fileSystem);
        if (fileSystem.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, fileSystem.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!fileSystemRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<FileSystem> result = fileSystemService.partialUpdate(fileSystem);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, fileSystem.getId().toString())
        );
    }

    /**
     * {@code GET  /file-systems} : get all the fileSystems.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of fileSystems in body.
     */
    @GetMapping("")
    public ResponseEntity<List<FileSystem>> getAllFileSystems(@org.springdoc.core.annotations.ParameterObject Pageable pageable) {
        LOG.debug("REST request to get a page of FileSystems");
        Page<FileSystem> page = fileSystemService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /file-systems/:id} : get the "id" fileSystem.
     *
     * @param id the id of the fileSystem to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the fileSystem, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<FileSystem> getFileSystem(@PathVariable("id") Long id) {
        LOG.debug("REST request to get FileSystem : {}", id);
        Optional<FileSystem> fileSystem = fileSystemService.findOne(id);
        return ResponseUtil.wrapOrNotFound(fileSystem);
    }

    /**
     * {@code DELETE  /file-systems/:id} : delete the "id" fileSystem.
     *
     * @param id the id of the fileSystem to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFileSystem(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete FileSystem : {}", id);
        fileSystemService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
