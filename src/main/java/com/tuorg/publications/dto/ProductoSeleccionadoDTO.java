package com.tuorg.publications.dto;

import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import com.fasterxml.jackson.annotation.JsonProperty;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductoSeleccionadoDTO {


    private String nombre;
    private BigDecimal precio;

    @JsonProperty("porcentaje_ganancia")
    private BigDecimal porcentajeGanancia;

    @JsonProperty("ganancia_esperada")
    private BigDecimal gananciaEsperada;

}
