package net.vinograd.technicalserviceapi.equipment.service;

import lombok.RequiredArgsConstructor;
import net.vinograd.technicalserviceapi.equipment.dto.EquipmentCreationDTO;
import net.vinograd.technicalserviceapi.equipment.dto.EquipmentResponseDTO;
import net.vinograd.technicalserviceapi.equipment.mapper.EquipmentToDTOMapper;
import net.vinograd.technicalserviceapi.equipment.model.Equipment;
import net.vinograd.technicalserviceapi.equipment.repository.EquipmentJpaRepository;
import net.vinograd.technicalserviceapi.exception.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EquipmentService {

    private final EquipmentJpaRepository repository;

    @Transactional
    public EquipmentResponseDTO saveNew(EquipmentCreationDTO creationDTO) {
        Equipment equipment = new Equipment(creationDTO.getInventoryNumber(), creationDTO.getEquipmentName());
        return EquipmentToDTOMapper.mapToDTO(repository.save(equipment));
    }

    @Transactional
    public Equipment findById(UUID id) {
        return this.repository.findById(id).orElseThrow(() ->
                new EntityNotFoundException(Equipment.class, id));
    }

    @Transactional
    public void deleteById(UUID id) {
        this.repository.deleteById(id);
    }

}