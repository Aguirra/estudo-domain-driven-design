package estudo.domain;

import java.util.Objects;

public class Cpf {

    private final String valor;

    public Cpf(String valor) {

        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("CPF inválido");
        }

        if (!valor.matches("\\d+")) {
            throw new IllegalArgumentException("CPF inválido");
        }

        valor = String.format("%011d", Long.parseLong(valor));

        if (!isCPF(valor)) {
            throw new IllegalArgumentException("CPF inválido");
        }

        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Cpf cpf = (Cpf) o;
        return Objects.equals(valor, cpf.valor);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(valor);
    }

    @Override
    public String toString() {
        return "Cpf{" +
                "valor='" + valor + '\'' +
                '}';
    }

    public static boolean isCPF(String cpf) {
        // 1. Remove qualquer caractere que não seja número
        if (cpf == null) return false;
        cpf = cpf.replaceAll("\\D", "");

        // 2. CPF deve ter 11 dígitos e não pode ser uma sequência repetida (ex: 111.111.111-11)
        if (cpf.length() != 11 || cpf.matches("(\\d)\\1{10}")) {
            return false;
        }

        try {
            // --- Cálculo do 1º Dígito Verificador ---
            int soma = 0;
            int peso = 10;
            for (int i = 0; i < 9; i++) {
                // subtrair 48 converte o caractere numérico em seu valor inteiro real (ASCII)
                int num = (int) (cpf.charAt(i) - 48);
                soma += (num * peso);
                peso--;
            }

            int r = 11 - (soma % 11);
            char dig10 = (r == 10 || r == 11) ? '0' : (char) (r + 48);

            // --- Cálculo do 2º Dígito Verificador ---
            soma = 0;
            peso = 11;
            for (int i = 0; i < 10; i++) {
                int num = (int) (cpf.charAt(i) - 48);
                soma += (num * peso);
                peso--;
            }

            r = 11 - (soma % 11);
            char dig11 = (r == 10 || r == 11) ? '0' : (char) (r + 48);

            // 3. Verifica se os dígitos calculados batem com os dígitos reais do CPF
            return (dig10 == cpf.charAt(9)) && (dig11 == cpf.charAt(10));

        } catch (Exception e) {
            return false;
        }
    }
}
