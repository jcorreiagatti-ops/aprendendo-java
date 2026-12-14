package exercicios.exercicios_estrutura_poo.inicio.exercicios_praticos;
import java.util.Scanner;

public class Exercicio06 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] numeros = new double[3];

        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Digite o " + (i+1) + "° numero: ");
            numeros[i] = scanner.nextDouble();
        }

        double maior = numeros[0];

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] > maior) {
                maior = numeros[i];
            }
        }
        System.out.println(maior + " é o maior numero digitado ");

        scanner.close();
    }
}
