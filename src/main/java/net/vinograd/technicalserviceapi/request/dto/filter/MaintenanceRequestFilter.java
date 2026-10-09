package net.vinograd.technicalserviceapi.request.dto.filter;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.vinograd.technicalserviceapi.request.model.MaintenanceRequest;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class MaintenanceRequestFilter {

    MaintenanceRequest.Status status;

    BigDecimal minCost;

    BigDecimal maxCost;

    @Valid
    DateRange period;

}