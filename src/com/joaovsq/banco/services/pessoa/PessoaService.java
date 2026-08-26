package com.joaovsq.banco.services.pessoa;

import com.joaovsq.banco.enums.TipoPessoa;
import com.joaovsq.banco.models.pessoa.Pessoa;
import com.joaovsq.banco.models.pessoa.PessoaFisica;
import com.joaovsq.banco.models.pessoa.PessoaJuridica;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PessoaService {
    public Pessoa criarPessoa(TipoPessoa tipoPessoa) {
        Scanner scanner = new Scanner(System.in);
        List<String> dados = new ArrayList<>();

        Pessoa criador;

        if(tipoPessoa.equals(TipoPessoa.FISICA)) {
            System.out.println("Digite o nome: ");
            dados.add(scanner.nextLine());

            System.out.println("Digite o email: ");
            dados.add(scanner.nextLine());

            System.out.println("Digite o telefone: ");
            dados.add(scanner.nextLine());

            System.out.println("Digite o CPF: ");
            dados.add(scanner.nextLine());

            criador = new PessoaFisica();
        } else if(tipoPessoa.equals(TipoPessoa.JURIDICA)) {
            System.out.println("Digite o nome: ");
            dados.add(scanner.nextLine());

            System.out.println("Digite o email: ");
            dados.add(scanner.nextLine());

            System.out.println("Digite o telefone: ");
            dados.add(scanner.nextLine());

            System.out.println("Digite o CNPJ: ");
            dados.add(scanner.nextLine());

            System.out.println("Digite a razão social: ");
            dados.add(scanner.nextLine());

            criador = new PessoaJuridica();
        } else {
            System.out.println("Tipo de pessoa inválido.");
            return null;
        }

        return criador.criarPessoa(dados);
    }

    public Pessoa createPessoa(List<String> dados, TipoPessoa tipoPessoa) {
        Pessoa criador;

        if(tipoPessoa.equals(TipoPessoa.FISICA)) {
            criador = new PessoaFisica();
        } else if(tipoPessoa.equals(TipoPessoa.JURIDICA)) {
            criador = new PessoaJuridica();
        } else {
            System.out.println("Tipo de pessoa inválido.");
            return null;
        }

        return criador.criarPessoa(dados);
    }
}
