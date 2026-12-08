package exercicios.exercicios_logica_matematica.nivel_01_primeiros_passos;

public class Exercicio01 {
    String nome = "João Gabriel";
    int idade = 16;
    String curso = "DS-AMS";

    public static void main(String[] args) {
        Exercicio01 pessoa = new Exercicio01();

        System.out.println("Olá, JAVA");
        System.out.println("Nome: " + pessoa.nome );
        System.out.println("Idade: " + pessoa.idade );
        System.out.println("Curso: " + pessoa.curso);
    }
}
