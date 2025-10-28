package com.jio.tmsapp.repository;

import com.jio.tmsapp.domain.DynamicData;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the DynamicData entity.
 */
@SuppressWarnings("unused")
@Repository
public interface DynamicDataRepository extends JpaRepository<DynamicData, Long> {}
