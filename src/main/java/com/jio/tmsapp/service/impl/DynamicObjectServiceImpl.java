package com.jio.tmsapp.service.impl;

import com.jio.tmsapp.domain.DynamicObject;
import com.jio.tmsapp.repository.DynamicObjectRepository;
import com.jio.tmsapp.service.DynamicObjectService;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.jio.tmsapp.domain.DynamicObject}.
 */
@Service
@Transactional
public class DynamicObjectServiceImpl implements DynamicObjectService {

    private static final Logger LOG = LoggerFactory.getLogger(DynamicObjectServiceImpl.class);

    private final DynamicObjectRepository dynamicObjectRepository;

    public DynamicObjectServiceImpl(DynamicObjectRepository dynamicObjectRepository) {
        this.dynamicObjectRepository = dynamicObjectRepository;
    }

    @Override
    public DynamicObject save(DynamicObject dynamicObject) {
        LOG.debug("Request to save DynamicObject : {}", dynamicObject);
        return dynamicObjectRepository.save(dynamicObject);
    }

    @Override
    public DynamicObject update(DynamicObject dynamicObject) {
        LOG.debug("Request to update DynamicObject : {}", dynamicObject);
        return dynamicObjectRepository.save(dynamicObject);
    }

    @Override
    public Optional<DynamicObject> partialUpdate(DynamicObject dynamicObject) {
        LOG.debug("Request to partially update DynamicObject : {}", dynamicObject);

        return dynamicObjectRepository
            .findById(dynamicObject.getId())
            .map(existingDynamicObject -> {
                if (dynamicObject.getDataKey() != null) {
                    existingDynamicObject.setDataKey(dynamicObject.getDataKey());
                }
                if (dynamicObject.getDataValue() != null) {
                    existingDynamicObject.setDataValue(dynamicObject.getDataValue());
                }
                if (dynamicObject.getValueDataType() != null) {
                    existingDynamicObject.setValueDataType(dynamicObject.getValueDataType());
                }

                return existingDynamicObject;
            })
            .map(dynamicObjectRepository::save);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DynamicObject> findAll() {
        LOG.debug("Request to get all DynamicObjects");
        return dynamicObjectRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DynamicObject> findOne(Long id) {
        LOG.debug("Request to get DynamicObject : {}", id);
        return dynamicObjectRepository.findById(id);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete DynamicObject : {}", id);
        dynamicObjectRepository.deleteById(id);
    }
}
