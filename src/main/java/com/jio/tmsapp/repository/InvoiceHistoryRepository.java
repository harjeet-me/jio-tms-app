package com.jio.tmsapp.repository;

import com.jio.tmsapp.domain.InvoiceHistory;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the InvoiceHistory entity.
 */
@SuppressWarnings("unused")
@Repository
public interface InvoiceHistoryRepository extends JpaRepository<InvoiceHistory, Long> {}
