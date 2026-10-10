package net.vinograd.technicalserviceapi.request.dto.general;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CreateRequestDTO {

    @NotNull
    private UUID equipmentId;

    @NotNull
    @Positive
    private BigDecimal estimatedCost;

}