package com.joaovsq.banco.models.banco;

import com.joaovsq.banco.interfaces.Validavel;
import com.joaovsq.banco.models.conta.Conta;

import java.util.List;

public class Banco implements Validavel {

    private String nome;
    private String cnpj;
    private List<Conta> contas;

    public Banco() {}

    public Banco(String nome, String cnpj) {
        this.nome = nome;
        this.cnpj = cnpj;
    }

    public Banco(String nome, String cnpj, List<Conta> contas) {
        this.nome = nome;
        this.cnpj = cnpj;
        this.contas = contas;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public List<Conta> getContas() {
        return contas;
    }

    public void setContas(List<Conta> contas) {
        this.contas = contas;
    }

    @Override
    public boolean validarDocumento(String cnpj) {
        if(cnpj == null) {
            return false;
        }

        cnpj = cnpj.replaceAll("\\D", ""); // Remove all non-digit characters

        return cnpj.matches("\\d{14}"); // CNPJ must have 14 digits
    }
}
