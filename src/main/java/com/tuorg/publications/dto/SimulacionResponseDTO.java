package com.tuorg.publications.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SimulacionResponseDTO {

    private UUID simulacionId;
    private BigDecimal gananciaTotal;
    private List<ProductoSimuladoDTO> productosSeleccionados;



}