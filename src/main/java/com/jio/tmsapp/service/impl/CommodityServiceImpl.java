package com.jio.tmsapp.service.impl;

import com.jio.tmsapp.domain.Commodity;
import com.jio.tmsapp.repository.CommodityRepository;
import com.jio.tmsapp.service.CommodityService;
import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.jio.tmsapp.domain.Commodity}.
 */
@Service
@Transactional
public class CommodityServiceImpl implements CommodityService {

    private static final Logger LOG = LoggerFactory.getLogger(CommodityServiceImpl.class);

    private final CommodityRepository commodityRepository;

    public CommodityServiceImpl(CommodityRepository commodityRepository) {
        this.commodityRepository = commodityRepository;
    }

    @Override
    public Commodity save(Commodity commodity) {
        LOG.debug("Request to save Commodity : {}", commodity);
        return commodityRepository.save(commodity);
    }

    @Override
    public Commodity update(Commodity commodity) {
        LOG.debug("Request to update Commodity : {}", commodity);
        return commodityRepository.save(commodity);
    }

    @Override
    public Optional<Commodity> partialUpdate(Commodity commodity) {
        LOG.debug("Request to partially update Commodity : {}", commodity);

        return commodityRepository
            .findById(commodity.getId())
            .map(existingCommodity -> {
                if (commodity.getWeight() != null) {
                    existingCommodity.setWeight(commodity.getWeight());
                }
                if (commodity.getLoadValue() != null) {
                    existingCommodity.setLoadValue(commodity.getLoadValue());
                }

                return existingCommodity;
            })
            .map(commodityRepository::save);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Commodity> findAll() {
        LOG.debug("Request to get all Commodities");
        return commodityRepository.findAll();
    }

    /**
     *  Get all the commodities where Trip is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<Commodity> findAllWhereTripIsNull() {
        LOG.debug("Request to get all commodities where Trip is null");
        return StreamSupport.stream(commodityRepository.findAll().spliterator(), false)
            .filter(commodity -> commodity.getTrip() == null)
            .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Commodity> findOne(Long id) {
        LOG.debug("Request to get Commodity : {}", id);
        return commodityRepository.findById(id);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Commodity : {}", id);
        commodityRepository.deleteById(id);
    }
}
