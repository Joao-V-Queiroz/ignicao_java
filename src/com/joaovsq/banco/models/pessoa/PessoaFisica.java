package com.joaovsq.banco.models.pessoa;

import java.util.List;

public class PessoaFisica extends Pessoa {
    private String cpf;

    public PessoaFisica() {
        super();
    }

    public PessoaFisica(String nome, String email, String telefone, String cpf) {
        super(nome, email, telefone);
        this.cpf = cpf;
    }

    @Override
    public Pessoa criarPessoa(List<String> dados) {
        try {
            if(dados.size() < 4) {
                throw new IllegalArgumentException("Dados insuficientes para criar uma pessoa física.");
            } else {
                String nome = dados.get(0);
                String email = dados.get(1);
                String telefone = dados.get(2);
                String cpf = dados.get(3);

                return new PessoaFisica(nome, email, telefone, cpf);
            }
        } catch (Exception e) {
            System.out.println("Erro ao criar pessoa física: " + e.getMessage());
            return null;
        }
    }

    @Override
    public void exibirDados() {
        System.out.println("\n----------------------------------");
        System.out.println("\nDados do Titular");
        System.out.println("Nome: " + this.getNome());
        System.out.println("Email: " + this.getEmail());
        System.out.println("Telefone: " + this.getTelefone());
        System.out.println("CPF: " + this.getCpf());
        System.out.println("----------------------------------\n");
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

}
