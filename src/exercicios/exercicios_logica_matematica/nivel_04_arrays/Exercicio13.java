package exercicios.exercicios_logica_matematica.nivel_04_arrays;
import java.util.Scanner;

public class Exercicio13 {
    public static void main(String[] args) {
        Scanner array = new Scanner(System.in);
        int[] numeros = new int[5];

        for (int i = 0; i < numeros.length ; i++) {
            System.out.println("Digite o " + (i+1) + "° número: ");
            numeros[i] = array.nextInt();
        }

        int soma = 0;

        for(int num : numeros) {
            soma+=num;
        }

        System.out.println("Somas dos Valores do array é" + soma);

        array.close();
    }
}
