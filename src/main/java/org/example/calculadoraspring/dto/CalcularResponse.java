package org.example.calculadoraspring.dto;

import lombok.Getter;

@Getter
public class CalcularResponse {

    private final String operacao;
    private final Double valor1;
    private final Double valor2;
    private final Double resultado;
    private final String mensagem;

    public CalcularResponse(String operacao, Double valor1, Double valor2, Double resultado, String mensagem) {
        this.operacao = operacao;
        this.valor1 = valor1;
        this.valor2 = valor2;
        this.resultado = resultado;
        this.mensagem = mensagem;
    }

}
