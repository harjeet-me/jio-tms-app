package com.jio.tmsapp.service.impl;

import com.jio.tmsapp.domain.AddressList;
import com.jio.tmsapp.repository.AddressListRepository;
import com.jio.tmsapp.service.AddressListService;
import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.jio.tmsapp.domain.AddressList}.
 */
@Service
@Transactional
public class AddressListServiceImpl implements AddressListService {

    private static final Logger LOG = LoggerFactory.getLogger(AddressListServiceImpl.class);

    private final AddressListRepository addressListRepository;

    public AddressListServiceImpl(AddressListRepository addressListRepository) {
        this.addressListRepository = addressListRepository;
    }

    @Override
    public AddressList save(AddressList addressList) {
        LOG.debug("Request to save AddressList : {}", addressList);
        return addressListRepository.save(addressList);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AddressList> findAll() {
        LOG.debug("Request to get all AddressLists");
        return addressListRepository.findAll();
    }

    /**
     *  Get all the addressLists where Customer is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<AddressList> findAllWhereCustomerIsNull() {
        LOG.debug("Request to get all addressLists where Customer is null");
        return StreamSupport.stream(addressListRepository.findAll().spliterator(), false)
            .filter(addressList -> addressList.getCustomer() == null)
            .toList();
    }

    /**
     *  Get all the addressLists where Carrier is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<AddressList> findAllWhereCarrierIsNull() {
        LOG.debug("Request to get all addressLists where Carrier is null");
        return StreamSupport.stream(addressListRepository.findAll().spliterator(), false)
            .filter(addressList -> addressList.getCarrier() == null)
            .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<AddressList> findOne(Long id) {
        LOG.debug("Request to get AddressList : {}", id);
        return addressListRepository.findById(id);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete AddressList : {}", id);
        addressListRepository.deleteById(id);
    }
}
