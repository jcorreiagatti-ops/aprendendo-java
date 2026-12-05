package poo.nivel_04_arrays;

import java.util.Scanner;

public class Exercicio14 {
    public static void main(String[] args) {
        Scanner array = new Scanner(System.in);
        int[] numeros = new int[5];

        int maior = numeros[0];

        for (int i = 0; i < numeros.length ; i++) {
            System.out.println("Digite o " + (i+1) + "° número: ");
            numeros[i] = array.nextInt();
        }

        for (int i = 0; i < numeros.length; i++) {

            if (numeros[i] > maior) {
                maior = numeros[i];
            }

        }

        System.out.println("Maior Número: " + maior);
        array.close();
    }
}
