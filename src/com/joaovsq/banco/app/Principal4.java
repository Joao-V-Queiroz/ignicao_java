package com.joaovsq.banco.app;

import com.joaovsq.banco.models.banco.Banco;
import com.joaovsq.banco.models.conta.Conta;
import com.joaovsq.banco.models.pessoa.Pessoa;
import com.joaovsq.banco.models.pessoa.PessoaFisica;
import com.joaovsq.banco.services.banco.BancoService;
import com.joaovsq.banco.services.conta.ContaService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Principal4 {
    static void main() {

        ContaService contaService = new ContaService();
        BancoService bancoService = new BancoService();

        //criando pessoas físicas
        List<String> dadosPessoa1 = new ArrayList<>();
        dadosPessoa1.add("João da Silva");
        dadosPessoa1.add("joao@email.com");
        dadosPessoa1.add("11999999999");
        dadosPessoa1.add("123.456.789-00");

        List<String> dadosPessoa2 = new ArrayList<>();
        dadosPessoa2.add("Maria Oliveira");
        dadosPessoa2.add("maria@email.com");
        dadosPessoa2.add("11988888888");
        dadosPessoa2.add("987.654.321-00");

        List<String> dadosPessoa3 = new ArrayList<>();
        dadosPessoa3.add("Carlos Souza");
        dadosPessoa3.add("carlos@email.com");
        dadosPessoa3.add("11977777777");
        dadosPessoa3.add("111.222.333-44");

        Pessoa titular1 = new PessoaFisica();
        Pessoa titular2 = new PessoaFisica();
        Pessoa titular3 = new PessoaFisica();

        titular1 = titular1.criarPessoa(dadosPessoa1);
        titular2 = titular2.criarPessoa(dadosPessoa2);
        titular3 = titular3.criarPessoa(dadosPessoa3);


        List<Conta> contas = new ArrayList<>();
        int agencia = 1239;
        BigDecimal valorLimite = new BigDecimal("1000.00");

        Conta conta1 = contaService.criarContaEspecial(titular1, agencia, valorLimite);
        Conta conta2 = contaService.criarContaEspecial(titular2, agencia, valorLimite);
        Conta conta3 = contaService.criarContaEspecial(titular3, agencia, valorLimite);

        contas.add(conta1);
        contas.add(conta2);
        contas.add(conta3);

        Banco banco1 = bancoService.criarBanco("Banco do Brasil", "04.723.707/0001-87");
        bancoService.vincularConta(banco1, contas);
        bancoService.exibirDadosBanco(banco1);

    }
}
