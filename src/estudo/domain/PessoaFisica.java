package estudo.domain;

public class PessoaFisica extends  Pessoa{

    private Cpf cpf;

    public PessoaFisica(String nome, Cpf cpf) {
        super(nome);

        if(cpf == null) {
            throw new IllegalArgumentException("CPF é obrigatório");
        }

        this.cpf = cpf;
    }

    public Cpf getCpf() {
        return cpf;
    }

}
