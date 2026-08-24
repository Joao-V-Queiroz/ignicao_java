package com.joaovsq.banco.models.conta;

import com.joaovsq.banco.models.pessoa.Pessoa;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class ContaInvestimento extends Conta {

    public ContaInvestimento(Pessoa titular, int agencia, int numero) {
        super(titular, agencia, numero);
    }

    @Override
    public void debitarTarifaMensal() {
        if (getSaldoDisponivel().compareTo(new java.math.BigDecimal("10000")) < 0 && getSaldoDisponivel().compareTo(new java.math.BigDecimal("30")) > 0) {
            sacar(new BigDecimal("30"));
        }
    }

    public void creditarRendimentos(BigDecimal percentualJuros) {
        BigDecimal valorRendimentos = getSaldo().multiply(percentualJuros)
                .divide(new BigDecimal("100"), 2, RoundingMode.HALF_EVEN);
        depositar(valorRendimentos);
    }

}
