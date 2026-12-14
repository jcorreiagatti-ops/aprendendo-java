package exercicios.exercicios_logica_matematica.nivel_02_condicionais;
import java.util.Scanner;

public class Exercicio06 {
    public static void main(String[] args) {
        Scanner numero = new Scanner(System.in);

        System.out.println("Digite um número: ");
        int num1 = numero.nextInt();

        if (num1 > 0) {
            System.out.println("O número " + num1 + " é positivo");
        } else if(num1 < 0) {
            System.out.println("O número " + num1 + " é negativo");
        } else {
            System.out.println("O número é Zero");
        }

        numero.close();
    }
}
