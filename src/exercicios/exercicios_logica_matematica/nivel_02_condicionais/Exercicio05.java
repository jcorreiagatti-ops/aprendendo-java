package exercicios.exercicios_logica_matematica.nivel_02_condicionais;
import java.util.Scanner;

public class Exercicio05 {

    public static void main(String[] args) {
        Scanner p1 = new Scanner(System.in);

        System.out.println("--- Insira a idade: --- ");
        int idade = p1.nextInt();

        if (idade != 0 && idade<18) {
            System.out.println("Vc é menor de idade!!");
        } else if (idade >= 18){
            System.out.println("Vc é maior de Idade!!");
        } else {
            System.out.println("Número digitado Incorreto!!");
        }

        p1.close();
    }
}
