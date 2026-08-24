package com.joaovsq.banco.models.boleto;

import com.joaovsq.banco.interfaces.documentos.DocumentoEstornavel;
import com.joaovsq.banco.interfaces.documentos.DocumentoPagavel;
import com.joaovsq.banco.models.pessoa.Pessoa;

import java.math.BigDecimal;

public class Boleto implements DocumentoPagavel, DocumentoEstornavel {

    private Pessoa beneficiario;
    private BigDecimal valor;
    private boolean pago;

    public Boleto(Pessoa beneficiario, BigDecimal valor) {
        this.beneficiario = beneficiario;
        this.valor = valor;
    }

    @Override
    public void estornarPagamento() {
        pago = false;
    }

    @Override
    public BigDecimal getValorTotal() {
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
