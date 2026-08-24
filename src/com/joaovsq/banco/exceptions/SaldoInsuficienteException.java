package com.joaovsq.banco.exceptions;

/**
 * Exceção lançada quando o saldo de uma conta é insuficiente para realizar uma operação.
 */
public class SaldoInsuficienteException extends RuntimeException {

    public SaldoInsuficienteException(String message) {
        super(message);
    }

}
