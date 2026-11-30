package org.example.calculadoraspring.service;

import org.example.calculadoraspring.dto.AutenticarRequest;
import org.example.calculadoraspring.dto.AutenticarResponse;
import org.example.calculadoraspring.security.JwtUtil;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class AutenticacaoServiceTest {

    private final JwtUtil jwtUtil = mock(JwtUtil.class);
    private final AutenticacaoService service = new AutenticacaoService(jwtUtil);

    @Test
    void autenticarGeraTokenEResposta() {
        when(jwtUtil.generateToken("user", "senha")).thenReturn("token-123");
        when(jwtUtil.getExpiracaoMinutos()).thenReturn(10L);

        AutenticarRequest request = new AutenticarRequest();
        request.setUsuario("user");
        request.setSenha("senha");

        AutenticarResponse response = service.autenticar(request);

        assertEquals("token-123", response.getToken());
        assertEquals("Bearer", response.getTipo());
        assertNotNull(response.getExpiraEm());
        verify(jwtUtil).generateToken("user", "senha");
        verify(jwtUtil).getExpiracaoMinutos();
    }
}
