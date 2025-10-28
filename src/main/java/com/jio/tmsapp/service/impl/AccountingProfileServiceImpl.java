package com.jio.tmsapp.service.impl;

import com.jio.tmsapp.domain.AccountingProfile;
import com.jio.tmsapp.repository.AccountingProfileRepository;
import com.jio.tmsapp.service.AccountingProfileService;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.jio.tmsapp.domain.AccountingProfile}.
 */
@Service
@Transactional
public class AccountingProfileServiceImpl implements AccountingProfileService {

    private static final Logger LOG = LoggerFactory.getLogger(AccountingProfileServiceImpl.class);

    private final AccountingProfileRepository accountingProfileRepository;

    public AccountingProfileServiceImpl(AccountingProfileRepository accountingProfileRepository) {
        this.accountingProfileRepository = accountingProfileRepository;
    }

    @Override
    public AccountingProfile save(AccountingProfile accountingProfile) {
        LOG.debug("Request to save AccountingProfile : {}", accountingProfile);
        return accountingProfileRepository.save(accountingProfile);
    }

    @Override
    public AccountingProfile update(AccountingProfile accountingProfile) {
        LOG.debug("Request to update AccountingProfile : {}", accountingProfile);
        return accountingProfileRepository.save(accountingProfile);
    }

    @Override
    public Optional<AccountingProfile> partialUpdate(AccountingProfile accountingProfile) {
        LOG.debug("Request to partially update AccountingProfile : {}", accountingProfile);

        return accountingProfileRepository
            .findById(accountingProfile.getId())
            .map(existingAccountingProfile -> {
                if (accountingProfile.getType() != null) {
                    existingAccountingProfile.setType(accountingProfile.getType());
                }
                if (accountingProfile.getName() != null) {
                    existingAccountingProfile.setName(accountingProfile.getName());
                }
                if (accountingProfile.getCompany() != null) {
                    existingAccountingProfile.setCompany(accountingProfile.getCompany());
                }
                if (accountingProfile.getAddress() != null) {
                    existingAccountingProfile.setAddress(accountingProfile.getAddress());
                }
                if (accountingProfile.getPhone() != null) {
                    existingAccountingProfile.setPhone(accountingProfile.getPhone());
                }
                if (accountingProfile.getEmail() != null) {
                    existingAccountingProfile.setEmail(accountingProfile.getEmail());
                }
                if (accountingProfile.getBalance() != null) {
                    existingAccountingProfile.setBalance(accountingProfile.getBalance());
                }
                if (accountingProfile.getOver30() != null) {
                    existingAccountingProfile.setOver30(accountingProfile.getOver30());
                }
                if (accountingProfile.getOver60() != null) {
                    existingAccountingProfile.setOver60(accountingProfile.getOver60());
                }
                if (accountingProfile.getOver90() != null) {
                    existingAccountingProfile.setOver90(accountingProfile.getOver90());
                }
                if (accountingProfile.getProfile() != null) {
                    existingAccountingProfile.setProfile(accountingProfile.getProfile());
                }

                return existingAccountingProfile;
            })
            .map(accountingProfileRepository::save);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AccountingProfile> findAll() {
        LOG.debug("Request to get all AccountingProfiles");
        return accountingProfileRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<AccountingProfile> findOne(Long id) {
        LOG.debug("Request to get AccountingProfile : {}", id);
        return accountingProfileRepository.findById(id);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete AccountingProfile : {}", id);
        accountingProfileRepository.deleteById(id);
    }
}
