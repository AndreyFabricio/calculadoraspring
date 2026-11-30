package org.example.calculadoraspring.controller;

import org.example.calculadoraspring.dto.AutenticarRequest;
import org.example.calculadoraspring.dto.AutenticarResponse;
import org.example.calculadoraspring.service.AutenticacaoService;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class AutenticarControllerTest {

    private final AutenticacaoService service = mock(AutenticacaoService.class);
    private final AutenticarController controller = new AutenticarController(service);

    @Test
    void autenticarDelegaParaServiceERetorna200() {
        AutenticarRequest request = new AutenticarRequest();
        request.setUsuario("user");
        request.setSenha("senha");

        AutenticarResponse response =
                new AutenticarResponse("token-123", "Bearer", "2026-11-30T00:00:00Z");
        when(service.autenticar(request)).thenReturn(response);

        ResponseEntity<AutenticarResponse> result = controller.autenticar(request);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertSame(response, result.getBody());
        verify(service).autenticar(request);
    }
}
