package com.joaovsq.banco.models.boleto;

import com.joaovsq.banco.interfaces.documentos.DocumentoEstornavel;
import com.joaovsq.banco.interfaces.documentos.DocumentoPagavel;
import com.joaovsq.banco.models.pessoa.Pessoa;

public class Boleto implements DocumentoPagavel, DocumentoEstornavel {

    private Pessoa beneficiario;
    private double valor;
    private boolean pago;

    public Boleto(Pessoa beneficiario, double valor) {
        this.beneficiario = beneficiario;
        this.valor = valor;
    }

    @Override
    public void estornarPagamento() {
        pago = false;
    }

    @Override
    public double getValorTotal() {
        return valor;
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
