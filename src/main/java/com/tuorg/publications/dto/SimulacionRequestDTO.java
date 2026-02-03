package com.tuorg.publications.dto;


import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class SimulacionRequestDTO {

    private UUID usuarioId;
    private BigDecimal capitalDisponible;

    // Opcional: si no viene, se usan todos los productos activos
    private List<UUID> productos = new ArrayList<>();
}