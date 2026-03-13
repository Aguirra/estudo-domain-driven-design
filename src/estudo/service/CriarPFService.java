package estudo.service;

import estudo.domain.Cpf;
import estudo.domain.PessoaFisica;
import estudo.repository.PessoaRepository;

public class CriarPFService {

    private final PessoaRepository pessoaRepository = new PessoaRepository();

    public PessoaFisica criar(String nome, String  cpfValor) {

        Cpf cpf = new Cpf(cpfValor);
        PessoaFisica pessoa = new PessoaFisica(nome, cpf);

        // Persistir a pessoa no banco de dados ou realizar outras operações necessárias
        pessoaRepository.salvar(pessoa);

        return pessoa;
    }

}
