package org.example.calculadoraspring.exception;

import org.example.calculadoraspring.dto.ErroResponse;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    void trataErroDeNegocio() {
        ResponseEntity<ErroResponse> response = handler.handleNegocio(new DivisaoPorZeroException());

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals(400, response.getBody().getStatus());
        assertEquals("Erro de negócio.", response.getBody().getErro());
        assertTrue(response.getBody().getDetalhes().contains("Não é possível dividir por zero."));
    }

    @Test
    void trataJsonInvalido() {
        ResponseEntity<ErroResponse> response =
                handler.handleJsonInvalido(new HttpMessageNotReadableException("corpo inválido"));

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals(400, response.getBody().getStatus());
        assertEquals("JSON inválido.", response.getBody().getErro());
    }

    @Test
    void trataErroInterno() {
        ResponseEntity<ErroResponse> response = handler.handleErroInterno(new RuntimeException("erro"));

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertEquals(500, response.getBody().getStatus());
        assertEquals("Erro interno do servidor.", response.getBody().getErro());
    }
}
