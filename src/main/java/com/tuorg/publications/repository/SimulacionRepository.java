package com.tuorg.publications.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tuorg.publications.entity.Simulacion;

public interface SimulacionRepository extends JpaRepository<Simulacion, UUID> {

    List<Simulacion> findByUsuarioId(UUID usuarioId);
}