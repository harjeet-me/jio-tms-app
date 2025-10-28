package com.jio.tmsapp.service.impl;

import com.jio.tmsapp.domain.Carrier;
import com.jio.tmsapp.repository.CarrierRepository;
import com.jio.tmsapp.service.CarrierService;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.jio.tmsapp.domain.Carrier}.
 */
@Service
@Transactional
public class CarrierServiceImpl implements CarrierService {

    private static final Logger LOG = LoggerFactory.getLogger(CarrierServiceImpl.class);

    private final CarrierRepository carrierRepository;

    public CarrierServiceImpl(CarrierRepository carrierRepository) {
        this.carrierRepository = carrierRepository;
    }

    @Override
    public Carrier save(Carrier carrier) {
        LOG.debug("Request to save Carrier : {}", carrier);
        return carrierRepository.save(carrier);
    }

    @Override
    public Carrier update(Carrier carrier) {
        LOG.debug("Request to update Carrier : {}", carrier);
        return carrierRepository.save(carrier);
    }

    @Override
    public Optional<Carrier> partialUpdate(Carrier carrier) {
        LOG.debug("Request to partially update Carrier : {}", carrier);

        return carrierRepository
            .findById(carrier.getId())
            .map(existingCarrier -> {
                if (carrier.getCompany() != null) {
                    existingCarrier.setCompany(carrier.getCompany());
                }
                if (carrier.getFirstName() != null) {
                    existingCarrier.setFirstName(carrier.getFirstName());
                }
                if (carrier.getLastName() != null) {
                    existingCarrier.setLastName(carrier.getLastName());
                }
                if (carrier.getContactDesignation() != null) {
                    existingCarrier.setContactDesignation(carrier.getContactDesignation());
                }
                if (carrier.getEmail() != null) {
                    existingCarrier.setEmail(carrier.getEmail());
                }
                if (carrier.getPhoneNumber() != null) {
                    existingCarrier.setPhoneNumber(carrier.getPhoneNumber());
                }
                if (carrier.getPhoneNumberExt() != null) {
                    existingCarrier.setPhoneNumberExt(carrier.getPhoneNumberExt());
                }
                if (carrier.getPreffredContactType() != null) {
                    existingCarrier.setPreffredContactType(carrier.getPreffredContactType());
                }
                if (carrier.getWebsite() != null) {
                    existingCarrier.setWebsite(carrier.getWebsite());
                }
                if (carrier.getAlternateContactPerson() != null) {
                    existingCarrier.setAlternateContactPerson(carrier.getAlternateContactPerson());
                }
                if (carrier.getAlternateContactNumber() != null) {
                    existingCarrier.setAlternateContactNumber(carrier.getAlternateContactNumber());
                }
                if (carrier.getAlternatePhoneNumberExtention() != null) {
                    existingCarrier.setAlternatePhoneNumberExtention(carrier.getAlternatePhoneNumberExtention());
                }
                if (carrier.getAlternateContactEmail() != null) {
                    existingCarrier.setAlternateContactEmail(carrier.getAlternateContactEmail());
                }
                if (carrier.getPreferredContactTime() != null) {
                    existingCarrier.setPreferredContactTime(carrier.getPreferredContactTime());
                }
                if (carrier.getFax() != null) {
                    existingCarrier.setFax(carrier.getFax());
                }
                if (carrier.getAddress() != null) {
                    existingCarrier.setAddress(carrier.getAddress());
                }
                if (carrier.getStreetAddress() != null) {
                    existingCarrier.setStreetAddress(carrier.getStreetAddress());
                }
                if (carrier.getCity() != null) {
                    existingCarrier.setCity(carrier.getCity());
                }
                if (carrier.getStateProvince() != null) {
                    existingCarrier.setStateProvince(carrier.getStateProvince());
                }
                if (carrier.getCountry() != null) {
                    existingCarrier.setCountry(carrier.getCountry());
                }
                if (carrier.getPostalCode() != null) {
                    existingCarrier.setPostalCode(carrier.getPostalCode());
                }
                if (carrier.getDot() != null) {
                    existingCarrier.setDot(carrier.getDot());
                }
                if (carrier.getMc() != null) {
                    existingCarrier.setMc(carrier.getMc());
                }
                if (carrier.getTaxId() != null) {
                    existingCarrier.setTaxId(carrier.getTaxId());
                }
                if (carrier.getCompanyLogo() != null) {
                    existingCarrier.setCompanyLogo(carrier.getCompanyLogo());
                }
                if (carrier.getCompanyLogoContentType() != null) {
                    existingCarrier.setCompanyLogoContentType(carrier.getCompanyLogoContentType());
                }
                if (carrier.getCustomerSince() != null) {
                    existingCarrier.setCustomerSince(carrier.getCustomerSince());
                }
                if (carrier.getNotes() != null) {
                    existingCarrier.setNotes(carrier.getNotes());
                }
                if (carrier.getContract() != null) {
                    existingCarrier.setContract(carrier.getContract());
                }
                if (carrier.getContractContentType() != null) {
                    existingCarrier.setContractContentType(carrier.getContractContentType());
                }
                if (carrier.getStatus() != null) {
                    existingCarrier.setStatus(carrier.getStatus());
                }
                if (carrier.getPreffredCurrency() != null) {
                    existingCarrier.setPreffredCurrency(carrier.getPreffredCurrency());
                }
                if (carrier.getPayterms() != null) {
                    existingCarrier.setPayterms(carrier.getPayterms());
                }
                if (carrier.getTimeZone() != null) {
                    existingCarrier.setTimeZone(carrier.getTimeZone());
                }

                return existingCarrier;
            })
            .map(carrierRepository::save);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Carrier> findAll() {
        LOG.debug("Request to get all Carriers");
        return carrierRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Carrier> findOne(Long id) {
        LOG.debug("Request to get Carrier : {}", id);
        return carrierRepository.findById(id);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Carrier : {}", id);
        carrierRepository.deleteById(id);
    }
}
