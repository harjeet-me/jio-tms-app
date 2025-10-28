package com.jio.tmsapp.service;

import com.jio.tmsapp.domain.Report;
import java.util.List;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.jio.tmsapp.domain.Report}.
 */
public interface ReportService {
    /**
     * Save a report.
     *
     * @param report the entity to save.
     * @return the persisted entity.
     */
    Report save(Report report);

    /**
     * Updates a report.
     *
     * @param report the entity to update.
     * @return the persisted entity.
     */
    Report update(Report report);

    /**
     * Partially updates a report.
     *
     * @param report the entity to update partially.
     * @return the persisted entity.
     */
    Optional<Report> partialUpdate(Report report);

    /**
     * Get all the reports.
     *
     * @return the list of entities.
     */
    List<Report> findAll();

    /**
     * Get the "id" report.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<Report> findOne(Long id);

    /**
     * Delete the "id" report.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
