package net.vinograd.technicalserviceapi.request.dto.general;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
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

    @NotBlank
    private UUID equipmentId;

    @NotBlank
    @Min(0)
    private BigDecimal estimatedCost;

}