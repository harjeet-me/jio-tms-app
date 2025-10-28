package com.jio.tmsapp.repository;

import com.jio.tmsapp.domain.AccountHistory;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the AccountHistory entity.
 */
@SuppressWarnings("unused")
@Repository
public interface AccountHistoryRepository extends JpaRepository<AccountHistory, Long> {}
