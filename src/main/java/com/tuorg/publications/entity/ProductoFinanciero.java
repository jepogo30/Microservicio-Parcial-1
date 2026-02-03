package com.tuorg.publications.entity;

import java.math.BigDecimal;
import java.util.UUID;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "productos_financieros")
@Data
@NoArgsConstructor
public class ProductoFinanciero {

    @Id
    @Column(columnDefinition = "BINARY(16)")
    private UUID id;

    private String nombre;

    @Column(name = "tasa_interes")
    private BigDecimal tasaInteres;

    private boolean activo;
}
