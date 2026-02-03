package com.tuorg.publications.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tuorg.publications.entity.ProductoFinanciero;

public interface ProductoRepository
        extends JpaRepository<ProductoFinanciero, UUID> {

    List<ProductoFinanciero> findByActivoTrue();
}
