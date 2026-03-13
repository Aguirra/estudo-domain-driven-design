package estudo.repository;

import estudo.domain.Pessoa;
import estudo.domain.PessoaFisica;

public class PessoaRepository {

    public void salvar(Pessoa pessoa) {

        if (pessoa instanceof PessoaFisica pf) {
            System.out.println("Pessoa Criada: " + pf.getNome() + ", CPF: " + pf.getCpf().getValor());
        } else {
            System.out.println("Pessoa Criada: " + pessoa.getNome());
        }
    }
}
