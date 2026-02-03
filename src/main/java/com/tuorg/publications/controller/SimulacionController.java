package com.tuorg.publications.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tuorg.publications.dto.SimulacionRequestDTO;
import com.tuorg.publications.dto.SimulacionResponseDTO;
import com.tuorg.publications.dto.SimulacionResumenDTO;
import com.tuorg.publications.service.SimulacionService;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/simulaciones")
public class SimulacionController {

    private final SimulacionService simulacionService;

    public SimulacionController(SimulacionService simulacionService) {
        this.simulacionService = simulacionService;
    }

    // POST /simulaciones
    @PostMapping
    public SimulacionResponseDTO simular(
            @RequestBody SimulacionRequestDTO request) {
        return simulacionService.simular(request);
    }

    // GET /simulaciones/{usuarioId}
    @GetMapping("/{usuarioId}")
    public List<SimulacionResumenDTO> historial(
            @PathVariable("usuarioId") UUID usuarioId) {
        return simulacionService.obtenerHistorial(usuarioId);
    }
}
