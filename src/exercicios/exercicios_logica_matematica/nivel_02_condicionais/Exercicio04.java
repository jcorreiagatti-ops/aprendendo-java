package exercicios.exercicios_logica_matematica.nivel_02_condicionais;
import java.util.Scanner;

public class Exercicio04 {
    public static void main(String[] args) {
        Scanner notas = new Scanner(System.in);

        System.out.println("--- Média de Notas ---");
        System.out.println("Nota 1: ");
        double nota1 = notas.nextDouble();

        System.out.println("Nota 2: ");
        double nota2 = notas.nextDouble();

        System.out.println("Nota 3: ");
        double nota3 = notas.nextDouble();

        double media = (nota1 + nota2 + nota3) / 3;
        System.out.println("Média das Notas: " + media);

        notas.close();
    }
}
