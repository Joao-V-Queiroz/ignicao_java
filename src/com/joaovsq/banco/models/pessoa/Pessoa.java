package com.joaovsq.banco.models.pessoa;

import java.time.LocalDateTime;
import java.util.List;

public abstract class Pessoa {
    private String nome;
    private String email;
    private String telefone;
    private LocalDateTime dataCadastro;

    public Pessoa() {
    }

    public Pessoa(String nome, String email, String telefone, LocalDateTime dataCadastro) {
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.dataCadastro = dataCadastro;
    }

    public abstract Pessoa criarPessoa(List<String> dados);

    public abstract void exibirDados();

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public LocalDateTime getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(LocalDateTime dataCadastro) {
        this.dataCadastro = dataCadastro;
    }
}
