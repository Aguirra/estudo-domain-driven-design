package estudo.domain;

public abstract class Pessoa {

    private String nome;

    public Pessoa(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome inválido");
        }
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

}
