package com.jio.tmsapp.service;

import com.jio.tmsapp.domain.FileSystem;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.jio.tmsapp.domain.FileSystem}.
 */
public interface FileSystemService {
    /**
     * Save a fileSystem.
     *
     * @param fileSystem the entity to save.
     * @return the persisted entity.
     */
    FileSystem save(FileSystem fileSystem);

    /**
     * Updates a fileSystem.
     *
     * @param fileSystem the entity to update.
     * @return the persisted entity.
     */
    FileSystem update(FileSystem fileSystem);

    /**
     * Partially updates a fileSystem.
     *
     * @param fileSystem the entity to update partially.
     * @return the persisted entity.
     */
    Optional<FileSystem> partialUpdate(FileSystem fileSystem);

    /**
     * Get all the fileSystems.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<FileSystem> findAll(Pageable pageable);

    /**
     * Get the "id" fileSystem.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<FileSystem> findOne(Long id);

    /**
     * Delete the "id" fileSystem.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
