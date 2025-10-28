package com.jio.tmsapp.repository;

import com.jio.tmsapp.domain.AccountingProfile;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the AccountingProfile entity.
 */
@SuppressWarnings("unused")
@Repository
public interface AccountingProfileRepository extends JpaRepository<AccountingProfile, Long> {}
