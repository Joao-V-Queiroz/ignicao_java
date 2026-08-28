package com.joaovsq.banco.models.conta;

import com.joaovsq.banco.exceptions.SaldoInsuficienteException;
import com.joaovsq.banco.models.pessoa.Pessoa;

import java.math.BigDecimal;
import java.util.Objects;

public abstract class Conta {
    private Pessoa titular;
    private int agencia;
    private int numero;
    private BigDecimal saldo = BigDecimal.ZERO;

    public Conta(){

    }

    public Conta(Pessoa titular, int agencia, int numero) {
        Objects.requireNonNull(titular, "titular não pode ser nula");
        this.titular = titular;
        this.agencia = agencia;
        this.numero = numero;
    }

    public void setSaldo(BigDecimal saldo) {
        this.saldo = saldo;
    }

    public void depositar(BigDecimal valor){
        if(valor.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("Valor de depósito deve ser maior que zero.");
        }
        saldo = saldo.add(valor);
    }

    public void sacar(BigDecimal valor){
        if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Valor de saque deve ser maior que zero.");
        } else if(getSaldoDisponivel().subtract(valor).compareTo(BigDecimal.ZERO) < 0){
            throw new SaldoInsuficienteException("Saldo insuficiente para saque.");
        }
        saldo = saldo.subtract(valor);
    }

    public abstract void debitarTarifaMensal();

    public void sacar(BigDecimal valor, BigDecimal taxaSaque){
        sacar(valor.add(taxaSaque));
    }

    public Pessoa getTitular() {
        return titular;
    }

    public void setTitular(Pessoa titular) {
        this.titular = titular;
    }

    public int getAgencia() {
        return agencia;
    }

    public void setAgencia(int agencia) {
        this.agencia = agencia;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public BigDecimal getSaldoDisponivel() {
        return getSaldo();
    }

}
