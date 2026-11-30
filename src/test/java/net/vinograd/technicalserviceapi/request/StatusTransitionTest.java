package net.vinograd.technicalserviceapi.request;

import net.vinograd.technicalserviceapi.equipment.service.EquipmentService;
import net.vinograd.technicalserviceapi.exception.IllegalStateTransitionException;
import net.vinograd.technicalserviceapi.request.dto.general.MaintenanceRequestId;
import net.vinograd.technicalserviceapi.request.model.MaintenanceRequest;
import net.vinograd.technicalserviceapi.request.repository.MaintenanceRequestJpaRepository;
import net.vinograd.technicalserviceapi.request.service.MaintenanceRequestService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class StatusTransitionTest {


    @Mock
    MaintenanceRequestJpaRepository repository;

    @Mock
    EquipmentService  equipmentService;

    @InjectMocks
    MaintenanceRequestService service;


    @Test
    void rejectIllegalTransition() {
        MaintenanceRequest request = mock(MaintenanceRequest.class);

        when(repository.findById(any()))
                .thenReturn(Optional.of(request));

        when(request.getStatus())
                .thenReturn(MaintenanceRequest.Status.OPEN);

        assertThrows(IllegalStateTransitionException.class, () -> service.changeStatus(new MaintenanceRequestId(request.getId()), MaintenanceRequest.Status.IN_PROCESS, UUID.randomUUID()));

        verify(request, never()).updateStatus(any(), any());
    }

    @Test
    void acceptLegalTransition() {
        MaintenanceRequest request = mock(MaintenanceRequest.class);

        when(repository.findById(any()))
                .thenReturn(Optional.of(request));

        when(request.getStatus())
                .thenReturn(MaintenanceRequest.Status.OPEN);

        UUID techId = UUID.randomUUID();

        service.changeStatus(new MaintenanceRequestId(request.getId()), MaintenanceRequest.Status.APPROVED, techId);

        verify(request).updateStatus(MaintenanceRequest.Status.APPROVED, techId);
    }

}