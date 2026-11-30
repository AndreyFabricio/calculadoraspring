package org.example.calculadoraspring.dto;

import lombok.Getter;

import java.time.Instant;
import java.util.List;

@Getter
public class ErroResponse {

    private final int status;
    private final String erro;
    private final Instant timestamp;
    private final List<String> detalhes;

    public ErroResponse(int status, String erro, List<String> detalhes) {
        this.status = status;
        this.erro = erro;
        this.timestamp = Instant.now();
        this.detalhes = detalhes;
    }

}
