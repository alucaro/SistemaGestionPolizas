package com.example.demo.controller;

import com.example.demo.model.EstadoPoliza;
import com.example.demo.model.Poliza;
import com.example.demo.model.Riesgo;
import com.example.demo.model.TipoPoliza;
import com.example.demo.service.PolizaService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/polizas")
@RequiredArgsConstructor
public class PolizaController {

    private final PolizaService polizaService;

    @PostMapping
    public Poliza crear(@RequestBody Poliza poliza) {
        return polizaService.crearPoliza(poliza);
    }

    @GetMapping
    public List<Poliza> listar(@RequestParam(required = false) TipoPoliza tipo,
                               @RequestParam(required = false) EstadoPoliza estado) {
        return polizaService.listarPolizas(tipo, estado);
    }

    @GetMapping("/{id}/riesgos")
    public List<Riesgo> listarRiesgos(@PathVariable Long id) {
        return polizaService.listarRiesgosByPoliza(id);
    }

    @PostMapping("/{id}/renovar")
    public Poliza renovar(@PathVariable Long id, @RequestParam BigDecimal ipc) {
        return polizaService.renovarPoliza(id, ipc);
    }

    @PostMapping("/{id}/cancelar")
    public void cancelar(@PathVariable Long id) {
        polizaService.cancelarPoliza(id);
    }

    @PostMapping("/{id}/riesgos")
    public Riesgo agregarRiesgo(@PathVariable Long id, @RequestBody Riesgo riesgo) {
        return polizaService.agregarRiesgo(id, riesgo);
    }
}
