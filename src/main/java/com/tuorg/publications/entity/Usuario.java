package com.tuorg.publications.entity;

import java.math.BigDecimal;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import lombok.Data;

@Entity
@Table(name = "usuarios")
@Data
public class Usuario {

    @Id
    @GeneratedValue
    private UUID id;

    private String nombre;

    @Column(unique = true)
    private String email;

    @Column( name = "capital_disponible")
    private BigDecimal capitalDisponible;
}
