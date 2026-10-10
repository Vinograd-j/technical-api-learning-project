package net.vinograd.technicalserviceapi.request.api.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import net.vinograd.technicalserviceapi.request.dto.filter.MaintenanceRequestFilter;
import net.vinograd.technicalserviceapi.request.dto.general.MaintenanceRequestId;
import net.vinograd.technicalserviceapi.request.model.MaintenanceRequest;
import net.vinograd.technicalserviceapi.request.service.MaintenanceRequestService;
import net.vinograd.technicalserviceapi.request.dto.general.CreateRequestDTO;
import net.vinograd.technicalserviceapi.request.dto.general.MaintenanceRequestResponse;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/maintenance-requests")
@RequiredArgsConstructor
public class MaintenanceRequestController {

    private final MaintenanceRequestService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    MaintenanceRequestResponse createNew(@RequestBody @Valid CreateRequestDTO createDTO) {
        return this.service.createNewRequest(createDTO);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    MaintenanceRequestResponse finById(@PathVariable MaintenanceRequestId id) {
        return this.service.findById(id);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    Page<@NonNull MaintenanceRequestResponse> findAllByFilter(@ModelAttribute("request-filter") @Valid MaintenanceRequestFilter filter, Pageable pageable) {
        return this.service.findAllByFilter(filter, pageable);
    }

    @PatchMapping("/{id}/status")
    @ResponseStatus(HttpStatus.OK)
    void changeRequestStatus(@PathVariable MaintenanceRequestId id, @RequestBody MaintenanceRequest.Status status, @RequestAttribute("technicianId") UUID technicianId) {
        this.service.changeStatus(id, status, technicianId);
    }

}