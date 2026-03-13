package estudo.service;

import estudo.domain.Cpf;
import estudo.domain.Pessoa;
import estudo.domain.PessoaFisica;
import estudo.repository.PessoaRepository;

public class CriarPessoaService {

    private final PessoaRepository pessoaRepository = new PessoaRepository();

     public Pessoa criar(String nome, String documento) {

         if (documento == null || documento.isBlank()) {
             throw new IllegalArgumentException("Documento obrigatório");
         }

         // Tratar o documento, tirar espaços em branco, pontos e traços, e validar se é um CPF ou CNPJ
         documento = documento.trim().replaceAll("\\D", "");

         // se ele for igual ou menor que 11, é um possivel CPF, se for maior, é um possivel CNPJ
         if (documento.length() <= 11) {

             Cpf cpf = new Cpf(documento);
             PessoaFisica pessoa = new PessoaFisica(nome, cpf);
             pessoaRepository.salvar(pessoa);
             return pessoa;
         }

         throw new IllegalArgumentException("Documento inválido");
    }
}
