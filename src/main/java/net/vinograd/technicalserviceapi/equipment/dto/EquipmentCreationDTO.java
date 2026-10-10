package net.vinograd.technicalserviceapi.equipment.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class EquipmentCreationDTO {

    private String equipmentName;

    private String inventoryNumber;

}
