package exercicios.exercicios_logica_matematica.nivel_01_primeiros_passos;
import java.util.Scanner;

public class Exercicio02 {

    public static void main(String[] args) {
        Scanner nums = new Scanner(System.in);

        System.out.println("Digite o primeiro numero: ");
        int num1 = nums.nextInt();

        System.out.println("Digite o segundo numero: ");
        int num2 = nums.nextInt();

        int soma = num1 + num2;

        System.out.println("A soma de " + num1 + " + " + num2 + " = " + soma );

        nums.close();
    }

}
