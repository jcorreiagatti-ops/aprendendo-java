package exercicios.exercicios_logica_matematica.nivel_04_arrays;
import java.util.Scanner;

public class Exercicio12 {
    public static void main(String[] args) {
        Scanner array = new Scanner(System.in);
        int[] numerous = new int[5];

        for (int i = 0; i < numerous.length; i++) {
            System.out.println("Digite o " + (i+1) + "° numero");
            numerous[i] = array.nextInt();
        }

        for(int i = 0; i < numerous.length; i++) {
            System.out.println("Posição " + i + ": "+ numerous[i]);
        }

        array.close();
    }

}
