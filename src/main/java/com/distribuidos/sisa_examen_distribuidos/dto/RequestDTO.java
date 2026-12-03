package com.distribuidos.sisa_examen_distribuidos.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record RequestDTO(
        @NotNull @Min(0) Integer cantidad,
        @NotNull @DecimalMin("0") BigDecimal precio) {
}
