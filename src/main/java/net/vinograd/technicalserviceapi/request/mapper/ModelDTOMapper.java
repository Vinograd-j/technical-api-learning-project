package net.vinograd.technicalserviceapi.request.mapper;

import net.vinograd.technicalserviceapi.request.model.MaintenanceRequest;
import net.vinograd.technicalserviceapi.request.dto.general.MaintenanceRequestResponse;

public class ModelDTOMapper {

    public static MaintenanceRequestResponse mapToResponceDTO(MaintenanceRequest maintenanceRequest) {
        return new MaintenanceRequestResponse(
                maintenanceRequest.getId(),
                maintenanceRequest.getCreatedAt(),
                maintenanceRequest.getEstimatedCost()
        );
    }

}