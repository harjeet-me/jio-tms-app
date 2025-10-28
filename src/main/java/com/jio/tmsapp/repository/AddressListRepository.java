package com.jio.tmsapp.repository;

import com.jio.tmsapp.domain.AddressList;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the AddressList entity.
 */
@SuppressWarnings("unused")
@Repository
public interface AddressListRepository extends JpaRepository<AddressList, Long> {}
