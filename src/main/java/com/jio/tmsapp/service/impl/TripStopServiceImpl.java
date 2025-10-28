package com.jio.tmsapp.service.impl;

import com.jio.tmsapp.domain.TripStop;
import com.jio.tmsapp.repository.TripStopRepository;
import com.jio.tmsapp.service.TripStopService;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.jio.tmsapp.domain.TripStop}.
 */
@Service
@Transactional
public class TripStopServiceImpl implements TripStopService {

    private static final Logger LOG = LoggerFactory.getLogger(TripStopServiceImpl.class);

    private final TripStopRepository tripStopRepository;

    public TripStopServiceImpl(TripStopRepository tripStopRepository) {
        this.tripStopRepository = tripStopRepository;
    }

    @Override
    public TripStop save(TripStop tripStop) {
        LOG.debug("Request to save TripStop : {}", tripStop);
        return tripStopRepository.save(tripStop);
    }

    @Override
    public TripStop update(TripStop tripStop) {
        LOG.debug("Request to update TripStop : {}", tripStop);
        return tripStopRepository.save(tripStop);
    }

    @Override
    public Optional<TripStop> partialUpdate(TripStop tripStop) {
        LOG.debug("Request to partially update TripStop : {}", tripStop);

        return tripStopRepository
            .findById(tripStop.getId())
            .map(existingTripStop -> {
                if (tripStop.getEquipmentNo() != null) {
                    existingTripStop.setEquipmentNo(tripStop.getEquipmentNo());
                }
                if (tripStop.getTripType() != null) {
                    existingTripStop.setTripType(tripStop.getTripType());
                }
                if (tripStop.getPickupDate() != null) {
                    existingTripStop.setPickupDate(tripStop.getPickupDate());
                }
                if (tripStop.getDropDate() != null) {
                    existingTripStop.setDropDate(tripStop.getDropDate());
                }
                if (tripStop.getDriverInstruction() != null) {
                    existingTripStop.setDriverInstruction(tripStop.getDriverInstruction());
                }
                if (tripStop.getDriverCharge() != null) {
                    existingTripStop.setDriverCharge(tripStop.getDriverCharge());
                }

                return existingTripStop;
            })
            .map(tripStopRepository::save);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TripStop> findAll() {
        LOG.debug("Request to get all TripStops");
        return tripStopRepository.findAll();
    }

    public Page<TripStop> findAllWithEagerRelationships(Pageable pageable) {
        return tripStopRepository.findAllWithEagerRelationships(pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<TripStop> findOne(Long id) {
        LOG.debug("Request to get TripStop : {}", id);
        return tripStopRepository.findOneWithEagerRelationships(id);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete TripStop : {}", id);
        tripStopRepository.deleteById(id);
    }
}
