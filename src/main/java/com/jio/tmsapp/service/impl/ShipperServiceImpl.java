package com.jio.tmsapp.service.impl;

import com.jio.tmsapp.domain.Shipper;
import com.jio.tmsapp.repository.ShipperRepository;
import com.jio.tmsapp.service.ShipperService;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.jio.tmsapp.domain.Shipper}.
 */
@Service
@Transactional
public class ShipperServiceImpl implements ShipperService {

    private static final Logger LOG = LoggerFactory.getLogger(ShipperServiceImpl.class);

    private final ShipperRepository shipperRepository;

    public ShipperServiceImpl(ShipperRepository shipperRepository) {
        this.shipperRepository = shipperRepository;
    }

    @Override
    public Shipper save(Shipper shipper) {
        LOG.debug("Request to save Shipper : {}", shipper);
        return shipperRepository.save(shipper);
    }

    @Override
    public Shipper update(Shipper shipper) {
        LOG.debug("Request to update Shipper : {}", shipper);
        return shipperRepository.save(shipper);
    }

    @Override
    public Optional<Shipper> partialUpdate(Shipper shipper) {
        LOG.debug("Request to partially update Shipper : {}", shipper);

        return shipperRepository
            .findById(shipper.getId())
            .map(existingShipper -> {
                if (shipper.getCompany() != null) {
                    existingShipper.setCompany(shipper.getCompany());
                }
                if (shipper.getAddress() != null) {
                    existingShipper.setAddress(shipper.getAddress());
                }
                if (shipper.getStreetAddress() != null) {
                    existingShipper.setStreetAddress(shipper.getStreetAddress());
                }
                if (shipper.getCity() != null) {
                    existingShipper.setCity(shipper.getCity());
                }
                if (shipper.getStateProvince() != null) {
                    existingShipper.setStateProvince(shipper.getStateProvince());
                }
                if (shipper.getCountry() != null) {
                    existingShipper.setCountry(shipper.getCountry());
                }
                if (shipper.getPostalCode() != null) {
                    existingShipper.setPostalCode(shipper.getPostalCode());
                }
                if (shipper.getEmail() != null) {
                    existingShipper.setEmail(shipper.getEmail());
                }
                if (shipper.getPhone() != null) {
                    existingShipper.setPhone(shipper.getPhone());
                }
                if (shipper.getDot() != null) {
                    existingShipper.setDot(shipper.getDot());
                }
                if (shipper.getMc() != null) {
                    existingShipper.setMc(shipper.getMc());
                }
                if (shipper.getTaxId() != null) {
                    existingShipper.setTaxId(shipper.getTaxId());
                }
                if (shipper.getShippingNotes() != null) {
                    existingShipper.setShippingNotes(shipper.getShippingNotes());
                }
                if (shipper.getAppointment() != null) {
                    existingShipper.setAppointment(shipper.getAppointment());
                }
                if (shipper.getStatus() != null) {
                    existingShipper.setStatus(shipper.getStatus());
                }

                return existingShipper;
            })
            .map(shipperRepository::save);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Shipper> findAll() {
        LOG.debug("Request to get all Shippers");
        return shipperRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Shipper> findOne(Long id) {
        LOG.debug("Request to get Shipper : {}", id);
        return shipperRepository.findById(id);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Shipper : {}", id);
        shipperRepository.deleteById(id);
    }
}
