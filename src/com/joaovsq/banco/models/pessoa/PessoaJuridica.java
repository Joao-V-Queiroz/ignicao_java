package com.joaovsq.banco.models.pessoa;

import com.joaovsq.banco.interfaces.Validavel;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

public class PessoaJuridica extends Pessoa implements Validavel {
    private String cnpj;
    private String razaoSocial;

    public PessoaJuridica() {
        super();
    }

    public PessoaJuridica(String nome, String email, String telefone, String cnpj, String razaoSocial, LocalDateTime dataCadastro) {
        super(nome, email, telefone, dataCadastro);
        this.cnpj = cnpj;
        this.razaoSocial = razaoSocial;
    }

    @Override
    public Pessoa criarPessoa(List<String> dados) {
        try {
            if(dados.size() < 5) {
                throw new IllegalArgumentException("Dados insuficientes para criar uma pessoa jurídica.");
            } else {
                String nome = dados.get(0);
                String email = dados.get(1);
                String telefone = dados.get(2);
                String cnpj = dados.get(3);
                String razaoSocial = dados.get(4);
                LocalDateTime dataCadastro = LocalDateTime.now();

                if(!this.validarDocumento(cnpj)) {
                    throw new IllegalArgumentException("CNPJ inválido.");
                }

                return new PessoaJuridica(nome, email, telefone, cnpj, razaoSocial, dataCadastro);
            }
        } catch (Exception e) {
            System.out.println("Erro ao criar pessoa jurídica: " + e.getMessage());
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
        System.out.println("CNPJ: " + this.getCnpj());
        System.out.println("Razão Social: " + this.getRazaoSocial());
        System.out.println("----------------------------------\n");
    }

    @Override
    public boolean validarDocumento(String cnpj) {

        if(cnpj == null) {
            return false;
        }

        cnpj = cnpj.replaceAll("\\D", ""); // Remove all non-digit characters

        return cnpj.matches("\\d{14}"); // CNPJ must have 14 digits
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getRazaoSocial() {
        return razaoSocial;
    }

    public void setRazaoSocial(String razaoSocial) {
        this.razaoSocial = razaoSocial;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof PessoaJuridica that)) return false;
        return Objects.equals(cnpj, that.cnpj) && Objects.equals(razaoSocial, that.razaoSocial);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cnpj, razaoSocial);
    }
}
