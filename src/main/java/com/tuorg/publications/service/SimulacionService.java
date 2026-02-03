package com.tuorg.publications.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.tuorg.publications.dto.*;
import com.tuorg.publications.entity.*;
import com.tuorg.publications.repository.*;

@Service
public class SimulacionService {

    private final ProductoRepository productoRepository;
    private final SimulacionRepository simulacionRepository;
    private final UsuarioRepository usuarioRepository;

    public SimulacionService(ProductoRepository productoRepository,
                             SimulacionRepository simulacionRepository,
                             UsuarioRepository usuarioRepository) {
        this.productoRepository = productoRepository;
        this.simulacionRepository = simulacionRepository;
        this.usuarioRepository = usuarioRepository;
    }

    // -------------------------------
    // SIMULAR INVERSIÓN (SIN VALIDAR USUARIO)
    // -------------------------------
    public SimulacionResponseDTO simular(SimulacionRequestDTO request) {

        // Usuario opcional (puede ser null)
        Usuario usuario = null;
        if (request.getUsuarioId() != null) {
            usuario = usuarioRepository.findById(request.getUsuarioId())
                    .orElse(null);
        }

        BigDecimal capitalDisponible = request.getCapitalDisponible();

        // Productos a evaluar
        List<ProductoFinanciero> productos;

        if (request.getProductos() == null || request.getProductos().isEmpty()) {
            productos = productoRepository.findByActivoTrue();
        } else {
            productos = productoRepository.findAllById(request.getProductos());
        }

        BigDecimal capitalRestante = capitalDisponible;
        BigDecimal gananciaTotal = BigDecimal.ZERO;

        List<ProductoSimuladoDTO> productosSeleccionados = new ArrayList<>();

        for (ProductoFinanciero producto : productos) {

            if (capitalRestante.compareTo(BigDecimal.ZERO) <= 0) {
                break;
            }

            BigDecimal montoInvertido = capitalRestante;

            BigDecimal ganancia = montoInvertido
                    .multiply(producto.getTasaInteres())
                    .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);

            capitalRestante = capitalRestante.subtract(montoInvertido);
            gananciaTotal = gananciaTotal.add(ganancia);

            productosSeleccionados.add(
                    new ProductoSimuladoDTO(
                            producto.getId(),
                            producto.getNombre(),
                            montoInvertido,
                            ganancia
                    )
            );
        }

        // Guardar simulación (usuario puede ser null)
        Simulacion simulacion = new Simulacion();
        simulacion.setId(UUID.randomUUID());
        simulacion.setUsuario(usuario);
        simulacion.setCapitalInvertido(capitalDisponible);
        simulacion.setGananciaTotal(gananciaTotal);
        simulacion.setFecha(LocalDateTime.now());

        simulacionRepository.save(simulacion);

        return new SimulacionResponseDTO(
                simulacion.getId(),
                gananciaTotal,
                productosSeleccionados
        );
    }

    // -------------------------------
    // HISTORIAL POR USUARIO (solo si existe)
    // -------------------------------
    public List<SimulacionResumenDTO> obtenerHistorial(UUID usuarioId) {

        List<Simulacion> simulaciones =
                simulacionRepository.findByUsuarioId(usuarioId);

        List<SimulacionResumenDTO> respuesta = new ArrayList<>();

        for (Simulacion s : simulaciones) {
            respuesta.add(
                    new SimulacionResumenDTO(
                            s.getId(),
                            s.getFecha(),
                            s.getCapitalInvertido(),
                            s.getGananciaTotal()
                    )
            );
        }

        return respuesta;
    }
}
