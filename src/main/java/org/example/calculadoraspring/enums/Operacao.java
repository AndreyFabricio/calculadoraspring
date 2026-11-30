package org.example.calculadoraspring.enums;

import java.util.function.DoubleBinaryOperator;

/**
 * Operações suportadas pela calculadora.
 * <p>
 * O código numérico mantém compatibilidade com o campo {@code opt} do request.
 */
public enum Operacao {

    VALIDAR(0, "validação", null, null),
    SOMA(1, "soma", "+", (a, b) -> a + b),
    SUBTRACAO(2, "subtração", "-", (a, b) -> a - b),
    MULTIPLICACAO(3, "multiplicação", "*", (a, b) -> a * b),
    DIVISAO(4, "divisão", "/", (a, b) -> a / b);

    private final int codigo;
    private final String descricao;
    private final String simbolo;
    private final DoubleBinaryOperator operador;

    Operacao(int codigo, String descricao, String simbolo, DoubleBinaryOperator operador) {
        this.codigo = codigo;
        this.descricao = descricao;
        this.simbolo = simbolo;
        this.operador = operador;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getSimbolo() {
        return simbolo;
    }

    /**
     * Executa a operação aritmética. Não deve ser chamada para {@link #VALIDAR}.
     */
    public Double aplicar(Double a, Double b) {
        return operador.applyAsDouble(a, b);
    }

    /**
     * Converte o código numérico do request na operação correspondente.
     *
     * @throws IllegalArgumentException se o código for nulo ou não mapear nenhuma operação
     */
    public static Operacao fromCodigo(Integer codigo) {
        if (codigo == null) {
            throw new IllegalArgumentException("Operação não pode ser nula.");
        }
        for (Operacao operacao : values()) {
            if (operacao.codigo == codigo) {
                return operacao;
            }
        }
        throw new IllegalArgumentException("Operação inválida: " + codigo);
    }
}
