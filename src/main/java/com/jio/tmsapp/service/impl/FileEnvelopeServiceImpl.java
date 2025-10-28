package com.jio.tmsapp.service.impl;

import com.jio.tmsapp.domain.FileEnvelope;
import com.jio.tmsapp.repository.FileEnvelopeRepository;
import com.jio.tmsapp.service.FileEnvelopeService;
import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.jio.tmsapp.domain.FileEnvelope}.
 */
@Service
@Transactional
public class FileEnvelopeServiceImpl implements FileEnvelopeService {

    private static final Logger LOG = LoggerFactory.getLogger(FileEnvelopeServiceImpl.class);

    private final FileEnvelopeRepository fileEnvelopeRepository;

    public FileEnvelopeServiceImpl(FileEnvelopeRepository fileEnvelopeRepository) {
        this.fileEnvelopeRepository = fileEnvelopeRepository;
    }

    @Override
    public FileEnvelope save(FileEnvelope fileEnvelope) {
        LOG.debug("Request to save FileEnvelope : {}", fileEnvelope);
        return fileEnvelopeRepository.save(fileEnvelope);
    }

    @Override
    public FileEnvelope update(FileEnvelope fileEnvelope) {
        LOG.debug("Request to update FileEnvelope : {}", fileEnvelope);
        return fileEnvelopeRepository.save(fileEnvelope);
    }

    @Override
    public Optional<FileEnvelope> partialUpdate(FileEnvelope fileEnvelope) {
        LOG.debug("Request to partially update FileEnvelope : {}", fileEnvelope);

        return fileEnvelopeRepository
            .findById(fileEnvelope.getId())
            .map(existingFileEnvelope -> {
                if (fileEnvelope.getName() != null) {
                    existingFileEnvelope.setName(fileEnvelope.getName());
                }
                if (fileEnvelope.getDesc() != null) {
                    existingFileEnvelope.setDesc(fileEnvelope.getDesc());
                }

                return existingFileEnvelope;
            })
            .map(fileEnvelopeRepository::save);
    }

    @Override
    @Transactional(readOnly = true)
    public List<FileEnvelope> findAll() {
        LOG.debug("Request to get all FileEnvelopes");
        return fileEnvelopeRepository.findAll();
    }

    public Page<FileEnvelope> findAllWithEagerRelationships(Pageable pageable) {
        return fileEnvelopeRepository.findAllWithEagerRelationships(pageable);
    }

    /**
     *  Get all the fileEnvelopes where Email is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<FileEnvelope> findAllWhereEmailIsNull() {
        LOG.debug("Request to get all fileEnvelopes where Email is null");
        return StreamSupport.stream(fileEnvelopeRepository.findAll().spliterator(), false)
            .filter(fileEnvelope -> fileEnvelope.getEmail() == null)
            .toList();
    }

    /**
     *  Get all the fileEnvelopes where Customer is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<FileEnvelope> findAllWhereCustomerIsNull() {
        LOG.debug("Request to get all fileEnvelopes where Customer is null");
        return StreamSupport.stream(fileEnvelopeRepository.findAll().spliterator(), false)
            .filter(fileEnvelope -> fileEnvelope.getCustomer() == null)
            .toList();
    }

    /**
     *  Get all the fileEnvelopes where Trip is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<FileEnvelope> findAllWhereTripIsNull() {
        LOG.debug("Request to get all fileEnvelopes where Trip is null");
        return StreamSupport.stream(fileEnvelopeRepository.findAll().spliterator(), false)
            .filter(fileEnvelope -> fileEnvelope.getTrip() == null)
            .toList();
    }

    /**
     *  Get all the fileEnvelopes where Invoice is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<FileEnvelope> findAllWhereInvoiceIsNull() {
        LOG.debug("Request to get all fileEnvelopes where Invoice is null");
        return StreamSupport.stream(fileEnvelopeRepository.findAll().spliterator(), false)
            .filter(fileEnvelope -> fileEnvelope.getInvoice() == null)
            .toList();
    }

    /**
     *  Get all the fileEnvelopes where Driver is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<FileEnvelope> findAllWhereDriverIsNull() {
        LOG.debug("Request to get all fileEnvelopes where Driver is null");
        return StreamSupport.stream(fileEnvelopeRepository.findAll().spliterator(), false)
            .filter(fileEnvelope -> fileEnvelope.getDriver() == null)
            .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<FileEnvelope> findOne(Long id) {
        LOG.debug("Request to get FileEnvelope : {}", id);
        return fileEnvelopeRepository.findOneWithEagerRelationships(id);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete FileEnvelope : {}", id);
        fileEnvelopeRepository.deleteById(id);
    }
}
