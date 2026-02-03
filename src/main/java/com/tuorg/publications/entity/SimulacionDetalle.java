package com.tuorg.publications.entity;

import java.math.BigDecimal;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "simulacion_detalle")
@Data
public class SimulacionDetalle {

    @Id
    @GeneratedValue
    private UUID id;

    private String nombreProducto;
    private BigDecimal precio;
    private BigDecimal porcentajeGanancia;
    private BigDecimal gananciaEsperada;
}
