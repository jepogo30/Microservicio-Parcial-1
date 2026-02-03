package com.tuorg.publications.dto;

import java.math.BigDecimal;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class UsuarioDTO {

    private UUID id;
    private String nombre;
    private String email;
    private BigDecimal capitalDisponible;

}
