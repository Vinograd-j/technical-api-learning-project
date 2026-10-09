package net.vinograd.technicalserviceapi.request.dto.general;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
public class MaintenanceRequestResponse {

    private UUID id;

    private Instant creationDate;

    private BigDecimal estimatedCost;

}