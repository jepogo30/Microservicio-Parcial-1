package com.tuorg.publications.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tuorg.publications.entity.ProductoFinanciero;
import com.tuorg.publications.repository.ProductoRepository;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/productos")
public class ProductoController {

    private final ProductoRepository repo;

    public ProductoController(ProductoRepository repo){
          this.repo = repo;
    }

    @GetMapping
    public List<ProductoFinanciero> activos() {
        return repo.findByActivoTrue();
    }

}
