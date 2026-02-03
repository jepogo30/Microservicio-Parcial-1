package com.tuorg.publications.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tuorg.publications.entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, UUID> {}