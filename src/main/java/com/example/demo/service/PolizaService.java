package com.example.demo.service;

import com.example.demo.model.*;
import com.example.demo.repository.PolizaRepository;
import com.example.demo.repository.RiesgoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PolizaService {

    private final PolizaRepository polizaRepository;
    private final RiesgoRepository riesgoRepository;

    public Poliza crearPoliza(Poliza poliza) {
        poliza.setEstado(EstadoPoliza.VIGENTE);
        return polizaRepository.save(poliza);
    }

    public List<Poliza> listarPolizas(TipoPoliza tipo, EstadoPoliza estado) {
        if (tipo != null && estado != null) {
            return polizaRepository.findByTipoAndEstado(tipo, estado);
        }
        return polizaRepository.findAll();
    }

    public List<Riesgo> listarRiesgosByPoliza(Long polizaId) {
        Poliza poliza = polizaRepository.findById(polizaId)
                .orElseThrow(() -> new RuntimeException("Poliza no encontrada"));
        return poliza.getRiesgos();
    }

    @Transactional
    public Poliza renovarPoliza(Long id, BigDecimal ipc) {
        Poliza poliza = polizaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Poliza no encontrada"));

        if (poliza.getEstado() == EstadoPoliza.CANCELADA) {
            throw new RuntimeException("No se puede renovar una póliza cancelada");
        }

        BigDecimal multiplicador = BigDecimal.ONE.add(ipc.divide(new BigDecimal("100")));
        poliza.setCanonMensual(poliza.getCanonMensual().multiply(multiplicador));
        poliza.setPrimaTotal(poliza.getPrimaTotal().multiply(multiplicador));
        poliza.setEstado(EstadoPoliza.RENOVADA);

        return polizaRepository.save(poliza);
    }

    @Transactional
    public void cancelarPoliza(Long id) {
        Poliza poliza = polizaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Poliza no encontrada"));

        poliza.setEstado(EstadoPoliza.CANCELADA);
        poliza.getRiesgos().forEach(r -> r.setEstado(EstadoRiesgo.CANCELADO));
        polizaRepository.save(poliza);
    }

    @Transactional
    public Riesgo agregarRiesgo(Long polizaId, Riesgo riesgo) {
        Poliza poliza = polizaRepository.findById(polizaId)
                .orElseThrow(() -> new RuntimeException("Poliza no encontrada"));

        if (poliza.getTipo() == TipoPoliza.INDIVIDUAL && !poliza.getRiesgos().isEmpty()) {
            throw new RuntimeException("Una póliza individual solo puede tener 1 riesgo");
        }

        riesgo.setPoliza(poliza);
        riesgo.setEstado(EstadoRiesgo.ACTIVO);
        return riesgoRepository.save(riesgo);
    }

    @Transactional
    public void cancelarRiesgo(Long riesgoId) {
        Riesgo riesgo = riesgoRepository.findById(riesgoId)
                .orElseThrow(() -> new RuntimeException("Riesgo no encontrado"));

        riesgo.setEstado(EstadoRiesgo.CANCELADO);
        riesgoRepository.save(riesgo);
    }
}
