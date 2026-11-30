package poo.nivel_01_primeiros_passos;

public class Exercicio01 {
    String nome = "João Gabriel";
    int idade = 16;
    String curso = "DS-AMS";

    public static void main(String[] args) {
        Exercicio01 nome = new Exercicio01();
        Exercicio01 idade = new Exercicio01();
        Exercicio01 curso = new Exercicio01();
        System.out.println("Olá, JAVA");
        System.out.println( nome.nome + idade.idade + curso.curso);
    }
}
