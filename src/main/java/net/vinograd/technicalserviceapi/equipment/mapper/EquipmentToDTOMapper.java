package net.vinograd.technicalserviceapi.equipment.mapper;

import net.vinograd.technicalserviceapi.equipment.dto.EquipmentResponseDTO;
import net.vinograd.technicalserviceapi.equipment.model.Equipment;

public class EquipmentToDTOMapper {

    public static EquipmentResponseDTO mapToDTO(Equipment equipment) {
        return new EquipmentResponseDTO(
                equipment.getId(),
                equipment.getName(),
                equipment.getInventoryNumber()
        );
    }

}