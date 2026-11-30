package org.example.calculadoraspring.exception;

/**
 * Exceção base para erros de regra de negócio.
 * Resulta em HTTP 400 quando tratada pelo {@link GlobalExceptionHandler}.
 */
public class BusinessException extends RuntimeException {

    public BusinessException(String message) {
        super(message);
    }

}
