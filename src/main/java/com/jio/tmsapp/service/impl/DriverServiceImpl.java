package com.jio.tmsapp.service.impl;

import com.jio.tmsapp.domain.Driver;
import com.jio.tmsapp.repository.DriverRepository;
import com.jio.tmsapp.service.DriverService;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.jio.tmsapp.domain.Driver}.
 */
@Service
@Transactional
public class DriverServiceImpl implements DriverService {

    private static final Logger LOG = LoggerFactory.getLogger(DriverServiceImpl.class);

    private final DriverRepository driverRepository;

    public DriverServiceImpl(DriverRepository driverRepository) {
        this.driverRepository = driverRepository;
    }

    @Override
    public Driver save(Driver driver) {
        LOG.debug("Request to save Driver : {}", driver);
        return driverRepository.save(driver);
    }

    @Override
    public Driver update(Driver driver) {
        LOG.debug("Request to update Driver : {}", driver);
        return driverRepository.save(driver);
    }

    @Override
    public Optional<Driver> partialUpdate(Driver driver) {
        LOG.debug("Request to partially update Driver : {}", driver);

        return driverRepository
            .findById(driver.getId())
            .map(existingDriver -> {
                if (driver.getCompany() != null) {
                    existingDriver.setCompany(driver.getCompany());
                }
                if (driver.getFirstName() != null) {
                    existingDriver.setFirstName(driver.getFirstName());
                }
                if (driver.getLastName() != null) {
                    existingDriver.setLastName(driver.getLastName());
                }
                if (driver.getEmail() != null) {
                    existingDriver.setEmail(driver.getEmail());
                }
                if (driver.getPhoneNumber() != null) {
                    existingDriver.setPhoneNumber(driver.getPhoneNumber());
                }
                if (driver.getLicenceNumber() != null) {
                    existingDriver.setLicenceNumber(driver.getLicenceNumber());
                }
                if (driver.getDob() != null) {
                    existingDriver.setDob(driver.getDob());
                }
                if (driver.getCompanyJoinedOn() != null) {
                    existingDriver.setCompanyJoinedOn(driver.getCompanyJoinedOn());
                }
                if (driver.getCompanyLeftOn() != null) {
                    existingDriver.setCompanyLeftOn(driver.getCompanyLeftOn());
                }
                if (driver.getImage() != null) {
                    existingDriver.setImage(driver.getImage());
                }
                if (driver.getImageContentType() != null) {
                    existingDriver.setImageContentType(driver.getImageContentType());
                }
                if (driver.getLicenceImage() != null) {
                    existingDriver.setLicenceImage(driver.getLicenceImage());
                }
                if (driver.getLicenceImageContentType() != null) {
                    existingDriver.setLicenceImageContentType(driver.getLicenceImageContentType());
                }
                if (driver.getRemarks() != null) {
                    existingDriver.setRemarks(driver.getRemarks());
                }
                if (driver.getContractDoc() != null) {
                    existingDriver.setContractDoc(driver.getContractDoc());
                }
                if (driver.getContractDocContentType() != null) {
                    existingDriver.setContractDocContentType(driver.getContractDocContentType());
                }
                if (driver.getStatus() != null) {
                    existingDriver.setStatus(driver.getStatus());
                }

                return existingDriver;
            })
            .map(driverRepository::save);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Driver> findAll() {
        LOG.debug("Request to get all Drivers");
        return driverRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Driver> findOne(Long id) {
        LOG.debug("Request to get Driver : {}", id);
        return driverRepository.findById(id);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Driver : {}", id);
        driverRepository.deleteById(id);
    }
}
