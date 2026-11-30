package net.vinograd.technicalserviceapi.equipment.api.controller;

import lombok.RequiredArgsConstructor;
import net.vinograd.technicalserviceapi.equipment.dto.EquipmentCreationDTO;
import net.vinograd.technicalserviceapi.equipment.dto.EquipmentResponseDTO;
import net.vinograd.technicalserviceapi.equipment.mapper.EquipmentToDTOMapper;
import net.vinograd.technicalserviceapi.equipment.service.EquipmentService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/management/equipment")
@RequiredArgsConstructor
public class EquipmentController {

    private final EquipmentService service;

    @PostMapping("/new")
    @ResponseStatus(HttpStatus.CREATED)
    EquipmentResponseDTO createNewEquipment(@RequestBody EquipmentCreationDTO creationDTO) {
        return this.service.saveNew(creationDTO);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    EquipmentResponseDTO getEquipmentById(@PathVariable UUID id) {
        return EquipmentToDTOMapper.mapToDTO(service.findById(id));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    void deleteEquipment(@PathVariable UUID id) {
        this.service.deleteById(id);
    }

}