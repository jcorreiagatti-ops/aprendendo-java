package exercicios.exercicios_logica_matematica.nivel_02_condicionais;

import java.util.Scanner;

public class Exercicio07 {
    public static void main(String[] args) {
        Scanner media = new Scanner(System.in);

        System.out.println("Digite a média: ");
        double media1 = media.nextDouble();

        if (media1 >= 7) {
            System.out.println("Situação: Aprovado -> " +media1);
        } else if (media1 >= 5 && media1 < 7) {
            System.out.println("Situação: Recuperação -> " + media1);
        } else if (media1 >=0 && media1 < 5) {
            System.out.println("Situação: Reprovado -> " + media1);
        } else {
            System.out.println("Média digitada Incorreta: " + media1);
        }

        media.close();
    }
}
