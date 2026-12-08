package exercicios.exercicios_logica_matematica.nivel_01_primeiros_passos;
import java.util.Scanner;

public class Exercicio03 {
    public static void main (String[] args) {
        Scanner calculo = new Scanner(System.in);

        System.out.println("Digite o primeiro número: ");
        double val1 = calculo.nextDouble();

        System.out.println("Digite o segundo número: ");
        double val2 = calculo.nextDouble();

        double soma = val1 + val2;
        double mult = val1 * val2;
        double div = val1 / val2;
        double sub = val1 - val2;

        System.out.println("Soma: " + soma);
        System.out.println("Multiplicação: " + mult);
        System.out.println("Divisão: " + div);
        System.out.println("Subtração: " + sub);

        calculo.close();
    }
}
