package exercicios.exercicios_estrutura_poo.inicio.exercicios_praticos;
import java.util.Scanner;

/* Leia um número inteiro e diga se ele é par ou ímpar. */

public class Exercicio04 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o número para verificar se é impar ou par: ");
        int numero = scanner.nextInt();

        System.out.println( numero % 2 == 0 ? "O Número " + numero + "é Par" : "O Número " + numero + " é Ímpar");

        scanner.close();
    }

}
