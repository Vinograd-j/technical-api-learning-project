package net.vinograd.technicalserviceapi.request.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import net.vinograd.technicalserviceapi.equipment.model.Equipment;
import net.vinograd.technicalserviceapi.equipment.service.EquipmentService;
import net.vinograd.technicalserviceapi.exception.EntityNotFoundException;
import net.vinograd.technicalserviceapi.exception.IllegalStateTransitionException;
import net.vinograd.technicalserviceapi.request.dto.filter.MaintenanceRequestFilter;
import net.vinograd.technicalserviceapi.request.dto.general.MaintenanceRequestId;
import net.vinograd.technicalserviceapi.request.mapper.ModelDTOMapper;
import net.vinograd.technicalserviceapi.request.model.MaintenanceRequest;
import net.vinograd.technicalserviceapi.request.repository.MaintenanceRequestJpaRepository;
import net.vinograd.technicalserviceapi.request.dto.general.CreateRequestDTO;
import net.vinograd.technicalserviceapi.request.dto.general.MaintenanceRequestResponse;
import net.vinograd.technicalserviceapi.request.repository.specification.MaintenanceSpecification;
import net.vinograd.technicalserviceapi.util.DirectedGraph;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.PredicateSpecification;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.*;

@Service
@RequiredArgsConstructor
public class MaintenanceRequestService {

    private final MaintenanceRequestJpaRepository repository;

    private final EquipmentService equipmentService;

    private final DirectedGraph<MaintenanceRequest.Status> allowedTransitions = new DirectedGraph<>(
            Map.of(
                    MaintenanceRequest.Status.OPEN, List.of(MaintenanceRequest.Status.APPROVED, MaintenanceRequest.Status.REJECTED),
                    MaintenanceRequest.Status.APPROVED, List.of(MaintenanceRequest.Status.IN_PROCESS, MaintenanceRequest.Status.REJECTED),
                    MaintenanceRequest.Status.IN_PROCESS, List.of(MaintenanceRequest.Status.DONE)
            )
    );

    @Transactional
    public MaintenanceRequestResponse createNewRequest(CreateRequestDTO createDTO) {
        Equipment equipment = equipmentService.findById(createDTO.getEquipmentId());
        MaintenanceRequest request = new MaintenanceRequest(equipment, createDTO.getEstimatedCost(), Instant.now());

        return ModelDTOMapper.mapToResponceDTO(repository.save(request));
    }

    @Transactional
    public MaintenanceRequestResponse findById(MaintenanceRequestId requestId) {
        MaintenanceRequest request = repository.findById(requestId.id()).orElseThrow(() -> 
                new EntityNotFoundException(MaintenanceRequest.class,  requestId));
        
        return ModelDTOMapper.mapToResponceDTO(request);
    }

    @Transactional
    public Page<@NonNull MaintenanceRequestResponse> findAllByFilter(MaintenanceRequestFilter filter, Pageable pageable) {
        PredicateSpecification<@NonNull MaintenanceRequest> specification = PredicateSpecification.allOf(
                MaintenanceSpecification.hasStatus(filter.getStatus()),
                MaintenanceSpecification.maxPrice(filter.getMaxCost()),
                MaintenanceSpecification.minPrice(filter.getMinCost()),
                MaintenanceSpecification.createdBetween(filter.getPeriod())
        );

        return this.repository.findAll(Specification.where(specification), pageable).map(ModelDTOMapper::mapToResponceDTO);
    }

    @Transactional
    public void changeStatus(MaintenanceRequestId requestId, MaintenanceRequest.Status newStatus, UUID technicianId) {
        MaintenanceRequest request = repository.findById(requestId.id()).orElseThrow(() -> new EntityNotFoundException(MaintenanceRequest.class,  requestId));

        if (allowedTransitions.getNeighbors(request.getStatus()).contains(newStatus))
            request.updateStatus(newStatus, technicianId);
        else
            throw new IllegalStateTransitionException(request.getStatus().name(), newStatus.name());
    }

}