package exercicios.exercicios_estrutura_poo.inicio.exercicios_praticos;

/* declare variáveis com o tipo mais adequado para nome, idade, altura, se é estudante (sim/não) e a inicial do nome.
Imprima uma frase com todos os dados. */

public class Exercicio01 {
    public static void main(String[] args) {
        String nome = "João";
        int idade = 16;
        double altura = 1.80;
        boolean estudante = false;
        char inicialNome = 'J';

        String decisao;

        if (estudante) {
            decisao = "SIM";
        } else {
            decisao = "NÃO";
        }

        System.out.println("Me chamo " + nome + ", tenho " + idade + " anos, minha altura é " + altura + ", eu sou estudante " + decisao + ", a Inicial do meu Nome é " + inicialNome);

    }
}
