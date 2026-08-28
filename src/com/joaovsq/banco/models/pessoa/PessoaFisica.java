package com.joaovsq.banco.models.pessoa;

import com.joaovsq.banco.interfaces.Validavel;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

public class PessoaFisica extends Pessoa implements Validavel {
    private String cpf;

    public PessoaFisica() {
        super();
    }

    public PessoaFisica(String nome, String email, String telefone, String cpf, LocalDateTime dataCadastro) {
        super(nome, email, telefone, dataCadastro);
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
                LocalDateTime dataCadastro = LocalDateTime.now();

                if(!this.validarDocumento(cpf)) {
                    throw new IllegalArgumentException("CPF inválido.");
                }

                return new PessoaFisica(nome, email, telefone, cpf, dataCadastro);
            }
        } catch (Exception e) {
            System.out.println("Erro ao criar pessoa física: " + e.getMessage());
            return null;
        }
    }

    @Override
    public void exibirDados() {
        System.out.println("\n----------------------------------");
        System.out.println("Dados do Titular");
        System.out.println("Nome: " + this.getNome());
        System.out.println("Email: " + this.getEmail());
        System.out.println("Telefone: " + this.getTelefone());
        System.out.println("CPF: " + this.getCpf());
        System.out.println("----------------------------------\n");
    }

    @Override
    public boolean validarDocumento(String cpf) {

        if(cpf == null) {
            return false;
        }

        cpf = cpf.replaceAll("\\D", ""); // Remove all non-digit characters

        return cpf.matches("\\d{11}"); // Check if it has exactly 11 digits
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof PessoaFisica that)) return false;
        return Objects.equals(cpf, that.cpf);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(cpf);
    }
}
