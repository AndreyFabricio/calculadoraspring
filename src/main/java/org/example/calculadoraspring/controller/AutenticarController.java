package org.example.calculadoraspring.controller;

import org.example.calculadoraspring.dto.AutenticarRequest;
import org.example.calculadoraspring.dto.AutenticarResponse;
import org.example.calculadoraspring.service.AutenticacaoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@RestController
@RequestMapping("/autenticar")
public class AutenticarController {

    private final AutenticacaoService autenticacaoService;

    public AutenticarController(AutenticacaoService autenticacaoService) {
        this.autenticacaoService = autenticacaoService;
    }

    @PostMapping
    public ResponseEntity<AutenticarResponse> autenticar(@Valid @RequestBody AutenticarRequest request) {
        return ResponseEntity.ok(autenticacaoService.autenticar(request));
    }
}
