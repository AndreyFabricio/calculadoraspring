package org.example.calculadoraspring.dto;

import lombok.Getter;

@Getter
public class AutenticarResponse {

    private final String token;
    private final String tipo;
    private final String expiraEm;

    public AutenticarResponse(String token, String tipo, String expiraEm) {
        this.token = token;
        this.tipo = tipo;
        this.expiraEm = expiraEm;
    }

}
