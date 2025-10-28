package com.jio.tmsapp.repository;

import com.jio.tmsapp.domain.InvoiceReport;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the InvoiceReport entity.
 *
 * When extending this class, extend InvoiceReportRepositoryWithBagRelationships too.
 * For more information refer to https://github.com/jhipster/generator-jhipster/issues/17990.
 */
@Repository
public interface InvoiceReportRepository extends InvoiceReportRepositoryWithBagRelationships, JpaRepository<InvoiceReport, Long> {
    default Optional<InvoiceReport> findOneWithEagerRelationships(Long id) {
        return this.fetchBagRelationships(this.findById(id));
    }

    default List<InvoiceReport> findAllWithEagerRelationships() {
        return this.fetchBagRelationships(this.findAll());
    }

    default Page<InvoiceReport> findAllWithEagerRelationships(Pageable pageable) {
        return this.fetchBagRelationships(this.findAll(pageable));
    }
}
