package com.jio.tmsapp.service.impl;

import com.jio.tmsapp.domain.Discrim;
import com.jio.tmsapp.repository.DiscrimRepository;
import com.jio.tmsapp.service.DiscrimService;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.jio.tmsapp.domain.Discrim}.
 */
@Service
@Transactional
public class DiscrimServiceImpl implements DiscrimService {

    private static final Logger LOG = LoggerFactory.getLogger(DiscrimServiceImpl.class);

    private final DiscrimRepository discrimRepository;

    public DiscrimServiceImpl(DiscrimRepository discrimRepository) {
        this.discrimRepository = discrimRepository;
    }

    @Override
    public Discrim save(Discrim discrim) {
        LOG.debug("Request to save Discrim : {}", discrim);
        return discrimRepository.save(discrim);
    }

    @Override
    public Discrim update(Discrim discrim) {
        LOG.debug("Request to update Discrim : {}", discrim);
        return discrimRepository.save(discrim);
    }

    @Override
    public Optional<Discrim> partialUpdate(Discrim discrim) {
        LOG.debug("Request to partially update Discrim : {}", discrim);

        return discrimRepository
            .findById(discrim.getId())
            .map(existingDiscrim -> {
                if (discrim.getName() != null) {
                    existingDiscrim.setName(discrim.getName());
                }

                return existingDiscrim;
            })
            .map(discrimRepository::save);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Discrim> findAll() {
        LOG.debug("Request to get all Discrims");
        return discrimRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Discrim> findOne(Long id) {
        LOG.debug("Request to get Discrim : {}", id);
        return discrimRepository.findById(id);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Discrim : {}", id);
        discrimRepository.deleteById(id);
    }
}
