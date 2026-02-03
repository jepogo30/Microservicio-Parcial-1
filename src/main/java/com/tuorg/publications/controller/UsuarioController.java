package com.tuorg.publications.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tuorg.publications.entity.Usuario;
import com.tuorg.publications.repository.UsuarioRepository;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/usuarios")
public class UsuarioController {


    private final UsuarioRepository repo;

    public UsuarioController(UsuarioRepository repo){
            this.repo = repo;

    }

    @GetMapping
    public List<Usuario> Listar(){
        return repo.findAll();
    }
    

}
