package com.jio.tmsapp.repository;

import com.jio.tmsapp.domain.TripStopList;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the TripStopList entity.
 */
@SuppressWarnings("unused")
@Repository
public interface TripStopListRepository extends JpaRepository<TripStopList, Long> {}
