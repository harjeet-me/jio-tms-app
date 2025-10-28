package com.jio.tmsapp.service.impl;

import com.jio.tmsapp.domain.AccountHistory;
import com.jio.tmsapp.repository.AccountHistoryRepository;
import com.jio.tmsapp.service.AccountHistoryService;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.jio.tmsapp.domain.AccountHistory}.
 */
@Service
@Transactional
public class AccountHistoryServiceImpl implements AccountHistoryService {

    private static final Logger LOG = LoggerFactory.getLogger(AccountHistoryServiceImpl.class);

    private final AccountHistoryRepository accountHistoryRepository;

    public AccountHistoryServiceImpl(AccountHistoryRepository accountHistoryRepository) {
        this.accountHistoryRepository = accountHistoryRepository;
    }

    @Override
    public AccountHistory save(AccountHistory accountHistory) {
        LOG.debug("Request to save AccountHistory : {}", accountHistory);
        return accountHistoryRepository.save(accountHistory);
    }

    @Override
    public AccountHistory update(AccountHistory accountHistory) {
        LOG.debug("Request to update AccountHistory : {}", accountHistory);
        return accountHistoryRepository.save(accountHistory);
    }

    @Override
    public Optional<AccountHistory> partialUpdate(AccountHistory accountHistory) {
        LOG.debug("Request to partially update AccountHistory : {}", accountHistory);

        return accountHistoryRepository
            .findById(accountHistory.getId())
            .map(existingAccountHistory -> {
                if (accountHistory.getEnityName() != null) {
                    existingAccountHistory.setEnityName(accountHistory.getEnityName());
                }
                if (accountHistory.getEntityLink() != null) {
                    existingAccountHistory.setEntityLink(accountHistory.getEntityLink());
                }
                if (accountHistory.getAction() != null) {
                    existingAccountHistory.setAction(accountHistory.getAction());
                }

                return existingAccountHistory;
            })
            .map(accountHistoryRepository::save);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AccountHistory> findAll() {
        LOG.debug("Request to get all AccountHistories");
        return accountHistoryRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<AccountHistory> findOne(Long id) {
        LOG.debug("Request to get AccountHistory : {}", id);
        return accountHistoryRepository.findById(id);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete AccountHistory : {}", id);
        accountHistoryRepository.deleteById(id);
    }
}
