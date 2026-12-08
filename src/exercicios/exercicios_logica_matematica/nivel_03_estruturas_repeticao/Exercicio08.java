package exercicios.exercicios_logica_matematica.nivel_03_estruturas_repeticao;
import java.util.Scanner;

public class Exercicio08 {
    public static void main(String[] args) {
        Scanner numero = new Scanner(System.in);

        System.out.println("Até qual número deseja contar? ");
        int num1 = numero.nextInt();

        int i = 1;
        while(i <= num1){
            System.out.println(i);
            i++;
        }

        numero.close();
    }
}
