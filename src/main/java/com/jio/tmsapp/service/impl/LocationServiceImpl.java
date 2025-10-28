package com.jio.tmsapp.service.impl;

import com.jio.tmsapp.domain.Location;
import com.jio.tmsapp.repository.LocationRepository;
import com.jio.tmsapp.service.LocationService;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.jio.tmsapp.domain.Location}.
 */
@Service
@Transactional
public class LocationServiceImpl implements LocationService {

    private static final Logger LOG = LoggerFactory.getLogger(LocationServiceImpl.class);

    private final LocationRepository locationRepository;

    public LocationServiceImpl(LocationRepository locationRepository) {
        this.locationRepository = locationRepository;
    }

    @Override
    public Location save(Location location) {
        LOG.debug("Request to save Location : {}", location);
        return locationRepository.save(location);
    }

    @Override
    public Location update(Location location) {
        LOG.debug("Request to update Location : {}", location);
        return locationRepository.save(location);
    }

    @Override
    public Optional<Location> partialUpdate(Location location) {
        LOG.debug("Request to partially update Location : {}", location);

        return locationRepository
            .findById(location.getId())
            .map(existingLocation -> {
                if (location.getCompany() != null) {
                    existingLocation.setCompany(location.getCompany());
                }
                if (location.getAddress() != null) {
                    existingLocation.setAddress(location.getAddress());
                }
                if (location.getStreetAddress() != null) {
                    existingLocation.setStreetAddress(location.getStreetAddress());
                }
                if (location.getCity() != null) {
                    existingLocation.setCity(location.getCity());
                }
                if (location.getStateProvince() != null) {
                    existingLocation.setStateProvince(location.getStateProvince());
                }
                if (location.getCountry() != null) {
                    existingLocation.setCountry(location.getCountry());
                }
                if (location.getPostalCode() != null) {
                    existingLocation.setPostalCode(location.getPostalCode());
                }
                if (location.getLatitude() != null) {
                    existingLocation.setLatitude(location.getLatitude());
                }
                if (location.getLongitude() != null) {
                    existingLocation.setLongitude(location.getLongitude());
                }
                if (location.getAddressType() != null) {
                    existingLocation.setAddressType(location.getAddressType());
                }
                if (location.getValidFor() != null) {
                    existingLocation.setValidFor(location.getValidFor());
                }

                return existingLocation;
            })
            .map(locationRepository::save);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Location> findAll() {
        LOG.debug("Request to get all Locations");
        return locationRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Location> findOne(Long id) {
        LOG.debug("Request to get Location : {}", id);
        return locationRepository.findById(id);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Location : {}", id);
        locationRepository.deleteById(id);
    }
}
