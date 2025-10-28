package com.jio.tmsapp.repository;

import com.jio.tmsapp.domain.DynamicObject;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the DynamicObject entity.
 */
@SuppressWarnings("unused")
@Repository
public interface DynamicObjectRepository extends JpaRepository<DynamicObject, Long> {}
