package com.jio.tmsapp.repository;

import com.jio.tmsapp.domain.AuditInfo;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the AuditInfo entity.
 */
@SuppressWarnings("unused")
@Repository
public interface AuditInfoRepository extends JpaRepository<AuditInfo, Long> {}
