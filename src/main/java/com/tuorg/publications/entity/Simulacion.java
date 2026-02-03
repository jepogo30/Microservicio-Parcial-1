package com.tuorg.publications.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "simulaciones")
@Data
@NoArgsConstructor
public class Simulacion {

    @Id
    @Column(columnDefinition = "BINARY(16)")
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    @Column(name = "capital_invertido")
    private BigDecimal capitalInvertido;

    @Column(name = "ganancia_total")
    private BigDecimal gananciaTotal;

    private LocalDateTime fecha;
}
