package com.tuorg.publications.dto;

import java.math.BigDecimal;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductoSimuladoDTO {

    private UUID productoId;
    private String nombre;
    private BigDecimal montoInvertido;
    private BigDecimal ganancia;
}