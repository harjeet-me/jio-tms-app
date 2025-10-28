package com.jio.tmsapp.repository;

import com.jio.tmsapp.domain.Discrim;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Discrim entity.
 */
@SuppressWarnings("unused")
@Repository
public interface DiscrimRepository extends JpaRepository<Discrim, Long> {}
