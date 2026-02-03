package com.tuorg.publications.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SimulacionResumenDTO {

    private UUID simulacionId;
    private LocalDateTime fecha;
    private BigDecimal capitalInvertido;
    private BigDecimal gananciaTotal;
}
