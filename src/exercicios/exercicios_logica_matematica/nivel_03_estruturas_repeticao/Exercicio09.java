package exercicios.exercicios_logica_matematica.nivel_03_estruturas_repeticao;
import java.util.Scanner;

public class Exercicio09 {
    public static void main(String[] args) {
        Scanner tabuada = new Scanner(System.in);

        System.out.println("Digite um número: ");
        int num1 = tabuada.nextInt();

        System.out.println("=== TABUADA DO " + num1 + " ===");
        for(int i = 1; i <= 10; i++) {
            System.out.println(i + " x " + num1 + " = " + i * num1);
        }

        tabuada.close();
    }
}