package exercicios.exercicios_estrutura_poo.inicio.exercicios_praticos;
import java.util.Scanner;

public class Exercicio05 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite uma nota de 0 a 10: ");
        double nota = scanner.nextDouble();

        if (nota >= 0 && nota <= 10) {
            if (nota >= 7) {
                System.out.println("Aprovado!!");
            } else if (nota >= 5) {
                System.out.println("Recuperação!!");
            } else {
                System.out.println("Reprovado!!");
            }
        } else {
            System.out.println("❌Nota Inválida❌");
        }

        scanner.close();
    }
}
