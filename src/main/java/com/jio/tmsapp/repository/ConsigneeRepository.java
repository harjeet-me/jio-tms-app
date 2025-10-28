package com.jio.tmsapp.repository;

import com.jio.tmsapp.domain.Consignee;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Consignee entity.
 */
@SuppressWarnings("unused")
@Repository
public interface ConsigneeRepository extends JpaRepository<Consignee, Long> {}
