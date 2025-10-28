package com.jio.tmsapp.service.impl;

import com.jio.tmsapp.domain.Trip;
import com.jio.tmsapp.repository.TripRepository;
import com.jio.tmsapp.service.TripService;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.jio.tmsapp.domain.Trip}.
 */
@Service
@Transactional
public class TripServiceImpl implements TripService {

    private static final Logger LOG = LoggerFactory.getLogger(TripServiceImpl.class);

    private final TripRepository tripRepository;

    public TripServiceImpl(TripRepository tripRepository) {
        this.tripRepository = tripRepository;
    }

    @Override
    public Trip save(Trip trip) {
        LOG.debug("Request to save Trip : {}", trip);
        return tripRepository.save(trip);
    }

    @Override
    public Trip update(Trip trip) {
        LOG.debug("Request to update Trip : {}", trip);
        return tripRepository.save(trip);
    }

    @Override
    public Optional<Trip> partialUpdate(Trip trip) {
        LOG.debug("Request to partially update Trip : {}", trip);

        return tripRepository
            .findById(trip.getId())
            .map(existingTrip -> {
                if (trip.getCustomTripNumber() != null) {
                    existingTrip.setCustomTripNumber(trip.getCustomTripNumber());
                }
                if (trip.getDescription() != null) {
                    existingTrip.setDescription(trip.getDescription());
                }
                if (trip.getShipmentNumber() != null) {
                    existingTrip.setShipmentNumber(trip.getShipmentNumber());
                }
                if (trip.getOrderNumber() != null) {
                    existingTrip.setOrderNumber(trip.getOrderNumber());
                }
                if (trip.getWeight() != null) {
                    existingTrip.setWeight(trip.getWeight());
                }
                if (trip.getLoadValue() != null) {
                    existingTrip.setLoadValue(trip.getLoadValue());
                }
                if (trip.getBol() != null) {
                    existingTrip.setBol(trip.getBol());
                }
                if (trip.getCurrentLocation() != null) {
                    existingTrip.setCurrentLocation(trip.getCurrentLocation());
                }
                if (trip.getStatus() != null) {
                    existingTrip.setStatus(trip.getStatus());
                }
                if (trip.getDetention() != null) {
                    existingTrip.setDetention(trip.getDetention());
                }
                if (trip.getChasisInTime() != null) {
                    existingTrip.setChasisInTime(trip.getChasisInTime());
                }
                if (trip.getHazmat() != null) {
                    existingTrip.setHazmat(trip.getHazmat());
                }
                if (trip.getRefrigerated() != null) {
                    existingTrip.setRefrigerated(trip.getRefrigerated());
                }
                if (trip.getLiftgate() != null) {
                    existingTrip.setLiftgate(trip.getLiftgate());
                }
                if (trip.getRecievedBy() != null) {
                    existingTrip.setRecievedBy(trip.getRecievedBy());
                }
                if (trip.getCoveredBy() != null) {
                    existingTrip.setCoveredBy(trip.getCoveredBy());
                }
                if (trip.getLoadType() != null) {
                    existingTrip.setLoadType(trip.getLoadType());
                }
                if (trip.getContainerSize() != null) {
                    existingTrip.setContainerSize(trip.getContainerSize());
                }
                if (trip.getNoOfContainer() != null) {
                    existingTrip.setNoOfContainer(trip.getNoOfContainer());
                }
                if (trip.getComments() != null) {
                    existingTrip.setComments(trip.getComments());
                }
                if (trip.getAutoGenerateInvoice() != null) {
                    existingTrip.setAutoGenerateInvoice(trip.getAutoGenerateInvoice());
                }

                return existingTrip;
            })
            .map(tripRepository::save);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Trip> findAll(Pageable pageable) {
        LOG.debug("Request to get all Trips");
        return tripRepository.findAll(pageable);
    }

    public Page<Trip> findAllWithEagerRelationships(Pageable pageable) {
        return tripRepository.findAllWithEagerRelationships(pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Trip> findOne(Long id) {
        LOG.debug("Request to get Trip : {}", id);
        return tripRepository.findOneWithEagerRelationships(id);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Trip : {}", id);
        tripRepository.deleteById(id);
    }
}
