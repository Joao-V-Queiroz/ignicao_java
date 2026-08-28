package com.joaovsq.banco.app;

import com.joaovsq.banco.enums.TipoPessoa;
import com.joaovsq.banco.models.pessoa.Pessoa;
import com.joaovsq.banco.models.pessoa.PessoaFisica;
import com.joaovsq.banco.models.pessoa.PessoaJuridica;
import com.joaovsq.banco.services.pessoa.PessoaService;

import java.util.ArrayList;
import java.util.List;

public class Principal3 {
    static void main() {

        PessoaService pessoaService = new PessoaService();
        List<String> dadosPessoa1 = new ArrayList<>();

            dadosPessoa1.add("Joao");
            dadosPessoa1.add("joaovsq@hotmail.com");
            dadosPessoa1.add("11999999999");
            dadosPessoa1.add("12345678900");

        List<String> dadosPessoa2 = new ArrayList<>();
            dadosPessoa2.add("Luziado Martins Ribeiro");
            dadosPessoa2.add("teste@novomundo.com");
            dadosPessoa2.add("11987654321");
            dadosPessoa2.add("51.390.923/0001-38");
            dadosPessoa2.add("Novo Mundo LTDA");

        Pessoa pessoaFisica = pessoaService.createPessoa(dadosPessoa1, TipoPessoa.FISICA);
        Pessoa pessoaJuridica = pessoaService.createPessoa(dadosPessoa2, TipoPessoa.JURIDICA);

        List<Pessoa> pessoas = new ArrayList<>();
            pessoas.add(pessoaFisica);
            pessoas.add(pessoaJuridica);

        System.out.println("\nQuantidade de pessoas(Física e Jurídica) cadastradas: " + pessoas.size());
        System.out.println("\nPrimeiro cadastro de pessoa: " + pessoas.getFirst().getNome());

        if(pessoas.getFirst() instanceof PessoaFisica) {
            System.out.println("\nO primeiro cadastro é uma pessoa física.");
        }else {
            System.out.println("\nO primeiro cadastro é uma pessoa jurídica.");
        }

        System.out.println("\nÚltimo cadastro de pessoa: " + pessoas.getLast().getNome());

        if(pessoas.getLast() instanceof PessoaFisica) {
            System.out.println("\nO último cadastro é uma pessoa física.");
        }else {
            System.out.println("\nO último cadastro é uma pessoa jurídica.");
        }

        System.out.println("\nExibindo dados de todas as pessoas cadastradas:\n");

        for(Pessoa pessoa : pessoas) {
            pessoa.exibirDados();
        }

        List<PessoaFisica> pessoasFisicas = pessoas.stream()
                .filter(PessoaFisica.class::isInstance)
                .map(PessoaFisica.class::cast)
                .toList();

        System.out.println("\nExibindo dados de pessoas físicas cadastradas:\n");

        for (PessoaFisica pf : pessoasFisicas) {
            pf.exibirDados();
        }

    }
}
