package com.jio.tmsapp.service.impl;

import com.jio.tmsapp.domain.Customer;
import com.jio.tmsapp.repository.CustomerRepository;
import com.jio.tmsapp.service.CustomerService;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.jio.tmsapp.domain.Customer}.
 */
@Service
@Transactional
public class CustomerServiceImpl implements CustomerService {

    private static final Logger LOG = LoggerFactory.getLogger(CustomerServiceImpl.class);

    private final CustomerRepository customerRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public Customer save(Customer customer) {
        LOG.debug("Request to save Customer : {}", customer);
        return customerRepository.save(customer);
    }

    @Override
    public Customer update(Customer customer) {
        LOG.debug("Request to update Customer : {}", customer);
        return customerRepository.save(customer);
    }

    @Override
    public Optional<Customer> partialUpdate(Customer customer) {
        LOG.debug("Request to partially update Customer : {}", customer);

        return customerRepository
            .findById(customer.getId())
            .map(existingCustomer -> {
                if (customer.getCompany() != null) {
                    existingCustomer.setCompany(customer.getCompany());
                }
                if (customer.getFirstName() != null) {
                    existingCustomer.setFirstName(customer.getFirstName());
                }
                if (customer.getLastName() != null) {
                    existingCustomer.setLastName(customer.getLastName());
                }
                if (customer.getDesignation() != null) {
                    existingCustomer.setDesignation(customer.getDesignation());
                }
                if (customer.getEmail() != null) {
                    existingCustomer.setEmail(customer.getEmail());
                }
                if (customer.getWebsite() != null) {
                    existingCustomer.setWebsite(customer.getWebsite());
                }
                if (customer.getPhoneNumber() != null) {
                    existingCustomer.setPhoneNumber(customer.getPhoneNumber());
                }
                if (customer.getPhoneNumberExt() != null) {
                    existingCustomer.setPhoneNumberExt(customer.getPhoneNumberExt());
                }
                if (customer.getPreffredContactType() != null) {
                    existingCustomer.setPreffredContactType(customer.getPreffredContactType());
                }
                if (customer.getFax() != null) {
                    existingCustomer.setFax(customer.getFax());
                }
                if (customer.getAddress() != null) {
                    existingCustomer.setAddress(customer.getAddress());
                }
                if (customer.getStreetAddress() != null) {
                    existingCustomer.setStreetAddress(customer.getStreetAddress());
                }
                if (customer.getCity() != null) {
                    existingCustomer.setCity(customer.getCity());
                }
                if (customer.getStateProvince() != null) {
                    existingCustomer.setStateProvince(customer.getStateProvince());
                }
                if (customer.getCountry() != null) {
                    existingCustomer.setCountry(customer.getCountry());
                }
                if (customer.getPostalCode() != null) {
                    existingCustomer.setPostalCode(customer.getPostalCode());
                }
                if (customer.getDot() != null) {
                    existingCustomer.setDot(customer.getDot());
                }
                if (customer.getMc() != null) {
                    existingCustomer.setMc(customer.getMc());
                }
                if (customer.getTaxId() != null) {
                    existingCustomer.setTaxId(customer.getTaxId());
                }
                if (customer.getCompanyLogo() != null) {
                    existingCustomer.setCompanyLogo(customer.getCompanyLogo());
                }
                if (customer.getCompanyLogoContentType() != null) {
                    existingCustomer.setCompanyLogoContentType(customer.getCompanyLogoContentType());
                }
                if (customer.getCustomerSince() != null) {
                    existingCustomer.setCustomerSince(customer.getCustomerSince());
                }
                if (customer.getNotes() != null) {
                    existingCustomer.setNotes(customer.getNotes());
                }
                if (customer.getContract() != null) {
                    existingCustomer.setContract(customer.getContract());
                }
                if (customer.getContractContentType() != null) {
                    existingCustomer.setContractContentType(customer.getContractContentType());
                }
                if (customer.getStatus() != null) {
                    existingCustomer.setStatus(customer.getStatus());
                }
                if (customer.getPreffredCurrency() != null) {
                    existingCustomer.setPreffredCurrency(customer.getPreffredCurrency());
                }
                if (customer.getPayterms() != null) {
                    existingCustomer.setPayterms(customer.getPayterms());
                }
                if (customer.getTimeZone() != null) {
                    existingCustomer.setTimeZone(customer.getTimeZone());
                }

                return existingCustomer;
            })
            .map(customerRepository::save);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Customer> findAll(Pageable pageable) {
        LOG.debug("Request to get all Customers");
        return customerRepository.findAll(pageable);
    }

    public Page<Customer> findAllWithEagerRelationships(Pageable pageable) {
        return customerRepository.findAllWithEagerRelationships(pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Customer> findOne(Long id) {
        LOG.debug("Request to get Customer : {}", id);
        return customerRepository.findOneWithEagerRelationships(id);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Customer : {}", id);
        customerRepository.deleteById(id);
    }
}
