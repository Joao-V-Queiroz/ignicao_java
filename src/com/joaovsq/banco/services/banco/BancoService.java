package com.joaovsq.banco.services.banco;

import com.joaovsq.banco.models.banco.Banco;
import com.joaovsq.banco.models.conta.Conta;

import java.util.Comparator;
import java.util.List;

public class BancoService {

    public Banco criarBanco(String nome, String cnpj) {
        try {
            Banco banco = new Banco(nome, cnpj);
            if (!banco.validarDocumento(cnpj)) {
                throw new IllegalArgumentException("CNPJ inválido.");
            }
            return banco;
        } catch (Exception e) {
            System.out.println("Erro ao criar banco: " + e.getMessage());
            return null;
        }
    }

    public void vincularConta(Banco banco, List<Conta> contas) {
        try {
            if(banco == null || contas.isEmpty()) {
                throw new IllegalArgumentException("Banco ou listas de contas vazias não podem ser nulos.");
            }
            for (Conta conta : contas) {
                banco.setContas(contas);
                System.out.println("Conta vinculada ao banco " + banco.getNome() + ": " + conta.getTitular().getNome());
            }
        } catch (Exception e) {
            System.out.println("Erro ao vincular conta ao banco: " + e.getMessage());
        }
    }

    public void listarContasOrdenadas(Banco banco) {
        try {
            if(banco.getContas().isEmpty()) {
                throw new IllegalArgumentException("O banco não possui contas vinculadas.");
            }
            banco.getContas().sort(Comparator.comparingInt(Conta::getNumero));
            for (Conta conta : banco.getContas()) {
                System.out.println("Conta: " + conta.getNumero() + "/" + conta.getAgencia() + " - Titular: " + conta.getTitular().getNome());
            }
        } catch (Exception e) {
            System.out.println("Erro ao listar contas ordenadas: " + e.getMessage());
        }
    }

    public void exibirDadosBanco(Banco banco) {
        try {
            if(banco == null) {
                throw new IllegalArgumentException("Banco não pode ser nulo.");
            }
            System.out.println("\n----------------------------------");
            System.out.println("Dados do Banco");
            System.out.println("Nome: " + banco.getNome());
            System.out.println("CNPJ: " + banco.getCnpj());
            System.out.println("Total de Contas Vinculadas: " + banco.getContas().size());
            System.out.println("Contas Vinculadas: ");
            this.listarContasOrdenadas(banco);
            System.out.println("----------------------------------\n");
        } catch (Exception e) {
            System.out.println("Erro ao exibir dados do banco: " + e.getMessage());
        }
    }

}
