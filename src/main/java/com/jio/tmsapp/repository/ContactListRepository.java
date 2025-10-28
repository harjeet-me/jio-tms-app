package com.jio.tmsapp.repository;

import com.jio.tmsapp.domain.ContactList;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ContactList entity.
 */
@SuppressWarnings("unused")
@Repository
public interface ContactListRepository extends JpaRepository<ContactList, Long> {}
