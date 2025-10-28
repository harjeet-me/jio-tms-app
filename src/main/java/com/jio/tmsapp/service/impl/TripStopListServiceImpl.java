package com.jio.tmsapp.service.impl;

import com.jio.tmsapp.domain.TripStopList;
import com.jio.tmsapp.repository.TripStopListRepository;
import com.jio.tmsapp.service.TripStopListService;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.jio.tmsapp.domain.TripStopList}.
 */
@Service
@Transactional
public class TripStopListServiceImpl implements TripStopListService {

    private static final Logger LOG = LoggerFactory.getLogger(TripStopListServiceImpl.class);

    private final TripStopListRepository tripStopListRepository;

    public TripStopListServiceImpl(TripStopListRepository tripStopListRepository) {
        this.tripStopListRepository = tripStopListRepository;
    }

    @Override
    public TripStopList save(TripStopList tripStopList) {
        LOG.debug("Request to save TripStopList : {}", tripStopList);
        return tripStopListRepository.save(tripStopList);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TripStopList> findAll() {
        LOG.debug("Request to get all TripStopLists");
        return tripStopListRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<TripStopList> findOne(Long id) {
        LOG.debug("Request to get TripStopList : {}", id);
        return tripStopListRepository.findById(id);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete TripStopList : {}", id);
        tripStopListRepository.deleteById(id);
    }
}
