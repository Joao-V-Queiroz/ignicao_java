package com.joaovsq.banco.models.holerite;

import com.joaovsq.banco.interfaces.documentos.DocumentoPagavel;
import com.joaovsq.banco.models.pessoa.Pessoa;

import java.math.BigDecimal;

public class Holerite implements DocumentoPagavel {

    private Pessoa funcionario;
    private BigDecimal valorHora;
    private int qtdeHorasTrabalhadas;
    private boolean pago;

    public Holerite(Pessoa funcionario, BigDecimal valorHora, int qtdeHorasTrabalhadas) {
        this.funcionario = funcionario;
        this.valorHora = valorHora;
        this.qtdeHorasTrabalhadas = qtdeHorasTrabalhadas;
    }

    @Override
    public BigDecimal getValorTotal() {
        return valorHora.multiply(new BigDecimal(qtdeHorasTrabalhadas));
    }

    @Override
    public boolean estaPago() {
        return pago;
    }

    @Override
    public void quitarPagamento() {
        pago = true;
    }
}
