package exercicios.exercicios_logica_matematica.nivel_03_estruturas_repeticao;
import java.util.Scanner;

public class Exercicio10 {
    public static void main(String[] args) {
        Scanner numeros = new Scanner(System.in);
        int soma = 0;

        for(int i = 1; i <= 5; i++) {
            System.out.println("Digite o " + i + "° número ");
            int num = numeros.nextInt();
            soma+=num;
        }

        System.out.println("Soma total dos numeros digitados: " + soma);

        numeros.close();

    }
}
