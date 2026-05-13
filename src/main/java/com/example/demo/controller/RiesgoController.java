package com.example.demo.controller;

import com.example.demo.service.PolizaService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/riesgos")
@RequiredArgsConstructor
public class RiesgoController {

    private final PolizaService polizaService;

    @PostMapping("/{id}/cancelar")
    public void cancelar(@PathVariable Long id) {
        polizaService.cancelarRiesgo(id);
    }
}
