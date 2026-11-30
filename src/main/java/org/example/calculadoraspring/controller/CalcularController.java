package org.example.calculadoraspring.controller;

import org.example.calculadoraspring.dto.CalcularRequest;
import org.example.calculadoraspring.dto.CalcularResponse;
import org.example.calculadoraspring.service.CalculadoraService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/calcular")
public class CalcularController {

    private final CalculadoraService calculadoraService;

    public CalcularController(CalculadoraService calculadoraService) {
        this.calculadoraService = calculadoraService;
    }

    @PostMapping
    public ResponseEntity<CalcularResponse> calcular(@Valid @RequestBody CalcularRequest request) {
        return ResponseEntity.ok(calculadoraService.calcular(request));
    }
}
