package org.example.calculadoraspring.exception;

/**
 * Lançada quando uma operação tenta dividir por zero.
 */
public class DivisaoPorZeroException extends BusinessException {

    public DivisaoPorZeroException() {
        super("Não é possível dividir por zero.");
    }

}
