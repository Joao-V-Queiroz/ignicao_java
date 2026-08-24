package com.joaovsq.banco.models.holerite;

import com.joaovsq.banco.interfaces.documentos.DocumentoPagavel;
import com.joaovsq.banco.models.pessoa.Pessoa;

public class Holerite implements DocumentoPagavel {

    private Pessoa funcionario;
    private double valorHora;
    private int qtdeHorasTrabalhadas;
    private boolean pago;

    public Holerite(Pessoa funcionario, double valorHora, int qtdeHorasTrabalhadas) {
        this.funcionario = funcionario;
        this.valorHora = valorHora;
        this.qtdeHorasTrabalhadas = qtdeHorasTrabalhadas;
    }

    @Override
    public double getValorTotal() {
        return valorHora * qtdeHorasTrabalhadas;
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
