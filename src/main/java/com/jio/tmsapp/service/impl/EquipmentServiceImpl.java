package com.jio.tmsapp.service.impl;

import com.jio.tmsapp.domain.Equipment;
import com.jio.tmsapp.repository.EquipmentRepository;
import com.jio.tmsapp.service.EquipmentService;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.jio.tmsapp.domain.Equipment}.
 */
@Service
@Transactional
public class EquipmentServiceImpl implements EquipmentService {

    private static final Logger LOG = LoggerFactory.getLogger(EquipmentServiceImpl.class);

    private final EquipmentRepository equipmentRepository;

    public EquipmentServiceImpl(EquipmentRepository equipmentRepository) {
        this.equipmentRepository = equipmentRepository;
    }

    @Override
    public Equipment save(Equipment equipment) {
        LOG.debug("Request to save Equipment : {}", equipment);
        return equipmentRepository.save(equipment);
    }

    @Override
    public Equipment update(Equipment equipment) {
        LOG.debug("Request to update Equipment : {}", equipment);
        return equipmentRepository.save(equipment);
    }

    @Override
    public Optional<Equipment> partialUpdate(Equipment equipment) {
        LOG.debug("Request to partially update Equipment : {}", equipment);

        return equipmentRepository
            .findById(equipment.getId())
            .map(existingEquipment -> {
                if (equipment.getEnumber() != null) {
                    existingEquipment.setEnumber(equipment.getEnumber());
                }
                if (equipment.getType() != null) {
                    existingEquipment.setType(equipment.getType());
                }
                if (equipment.getOwnershiptype() != null) {
                    existingEquipment.setOwnershiptype(equipment.getOwnershiptype());
                }
                if (equipment.getStatus() != null) {
                    existingEquipment.setStatus(equipment.getStatus());
                }
                if (equipment.getVin() != null) {
                    existingEquipment.setVin(equipment.getVin());
                }
                if (equipment.getMake() != null) {
                    existingEquipment.setMake(equipment.getMake());
                }
                if (equipment.getModel() != null) {
                    existingEquipment.setModel(equipment.getModel());
                }
                if (equipment.getDescription() != null) {
                    existingEquipment.setDescription(equipment.getDescription());
                }
                if (equipment.getYear() != null) {
                    existingEquipment.setYear(equipment.getYear());
                }
                if (equipment.getYearPurchased() != null) {
                    existingEquipment.setYearPurchased(equipment.getYearPurchased());
                }
                if (equipment.getLicensePlateNumber() != null) {
                    existingEquipment.setLicensePlateNumber(equipment.getLicensePlateNumber());
                }
                if (equipment.getLicensePlateExp() != null) {
                    existingEquipment.setLicensePlateExp(equipment.getLicensePlateExp());
                }
                if (equipment.getInspectionStickerExp() != null) {
                    existingEquipment.setInspectionStickerExp(equipment.getInspectionStickerExp());
                }

                return existingEquipment;
            })
            .map(equipmentRepository::save);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Equipment> findAll() {
        LOG.debug("Request to get all Equipment");
        return equipmentRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Equipment> findOne(Long id) {
        LOG.debug("Request to get Equipment : {}", id);
        return equipmentRepository.findById(id);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Equipment : {}", id);
        equipmentRepository.deleteById(id);
    }
}
