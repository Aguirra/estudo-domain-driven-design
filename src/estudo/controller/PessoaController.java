package estudo.controller;

import estudo.domain.Pessoa;
import estudo.domain.PessoaFisica;
import estudo.service.CriarPFService;
import estudo.service.CriarPessoaService;

public class PessoaController {

    //private final CriarPFService criarPessoaFisicaService = new CriarPFService();
    private final CriarPessoaService criarPessoaService = new CriarPessoaService();

    //public PessoaFisica criarPessoaFisica(String nome, String cpf) {
    //    return criarPessoaFisicaService.criar(nome, cpf);
    //}

    public Pessoa criarPessoa(String nome, String cpf) {
        return criarPessoaService.criar(nome, cpf);
    }

}