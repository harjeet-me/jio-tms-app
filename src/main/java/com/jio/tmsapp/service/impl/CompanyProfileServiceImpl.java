package com.jio.tmsapp.service.impl;

import com.jio.tmsapp.domain.CompanyProfile;
import com.jio.tmsapp.repository.CompanyProfileRepository;
import com.jio.tmsapp.service.CompanyProfileService;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.jio.tmsapp.domain.CompanyProfile}.
 */
@Service
@Transactional
public class CompanyProfileServiceImpl implements CompanyProfileService {

    private static final Logger LOG = LoggerFactory.getLogger(CompanyProfileServiceImpl.class);

    private final CompanyProfileRepository companyProfileRepository;

    public CompanyProfileServiceImpl(CompanyProfileRepository companyProfileRepository) {
        this.companyProfileRepository = companyProfileRepository;
    }

    @Override
    public CompanyProfile save(CompanyProfile companyProfile) {
        LOG.debug("Request to save CompanyProfile : {}", companyProfile);
        return companyProfileRepository.save(companyProfile);
    }

    @Override
    public CompanyProfile update(CompanyProfile companyProfile) {
        LOG.debug("Request to update CompanyProfile : {}", companyProfile);
        return companyProfileRepository.save(companyProfile);
    }

    @Override
    public Optional<CompanyProfile> partialUpdate(CompanyProfile companyProfile) {
        LOG.debug("Request to partially update CompanyProfile : {}", companyProfile);

        return companyProfileRepository
            .findById(companyProfile.getId())
            .map(existingCompanyProfile -> {
                if (companyProfile.getActive() != null) {
                    existingCompanyProfile.setActive(companyProfile.getActive());
                }
                if (companyProfile.getCompany() != null) {
                    existingCompanyProfile.setCompany(companyProfile.getCompany());
                }
                if (companyProfile.getAddress() != null) {
                    existingCompanyProfile.setAddress(companyProfile.getAddress());
                }
                if (companyProfile.getStreetAddress() != null) {
                    existingCompanyProfile.setStreetAddress(companyProfile.getStreetAddress());
                }
                if (companyProfile.getCity() != null) {
                    existingCompanyProfile.setCity(companyProfile.getCity());
                }
                if (companyProfile.getStateProvince() != null) {
                    existingCompanyProfile.setStateProvince(companyProfile.getStateProvince());
                }
                if (companyProfile.getCountry() != null) {
                    existingCompanyProfile.setCountry(companyProfile.getCountry());
                }
                if (companyProfile.getPostalCode() != null) {
                    existingCompanyProfile.setPostalCode(companyProfile.getPostalCode());
                }
                if (companyProfile.getEmail() != null) {
                    existingCompanyProfile.setEmail(companyProfile.getEmail());
                }
                if (companyProfile.getWebsite() != null) {
                    existingCompanyProfile.setWebsite(companyProfile.getWebsite());
                }
                if (companyProfile.getPhoneNumber() != null) {
                    existingCompanyProfile.setPhoneNumber(companyProfile.getPhoneNumber());
                }
                if (companyProfile.getDot() != null) {
                    existingCompanyProfile.setDot(companyProfile.getDot());
                }
                if (companyProfile.getMc() != null) {
                    existingCompanyProfile.setMc(companyProfile.getMc());
                }
                if (companyProfile.getCompanyLogo() != null) {
                    existingCompanyProfile.setCompanyLogo(companyProfile.getCompanyLogo());
                }
                if (companyProfile.getCompanyLogoContentType() != null) {
                    existingCompanyProfile.setCompanyLogoContentType(companyProfile.getCompanyLogoContentType());
                }
                if (companyProfile.getProfileStatus() != null) {
                    existingCompanyProfile.setProfileStatus(companyProfile.getProfileStatus());
                }
                if (companyProfile.getPreffredCurrency() != null) {
                    existingCompanyProfile.setPreffredCurrency(companyProfile.getPreffredCurrency());
                }

                return existingCompanyProfile;
            })
            .map(companyProfileRepository::save);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CompanyProfile> findAll() {
        LOG.debug("Request to get all CompanyProfiles");
        return companyProfileRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<CompanyProfile> findOne(Long id) {
        LOG.debug("Request to get CompanyProfile : {}", id);
        return companyProfileRepository.findById(id);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete CompanyProfile : {}", id);
        companyProfileRepository.deleteById(id);
    }
}
