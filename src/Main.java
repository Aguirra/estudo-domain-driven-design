//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import estudo.controller.PessoaController;
import estudo.domain.Pessoa;

public class Main {

    public static void main(String[] args) {

        // Receber os dados de entrada, por exemplo, de um formulário ou de uma API
        String nome = "Ricardo";
        String cpf = "8308656838";
        //String cpf = "083.086.568-38";

        PessoaController controller = new PessoaController();
        Pessoa pessoa = controller.criarPessoa(nome, cpf);

        System.out.println("Pessoa retornada: " + pessoa.getNome());
    }

}