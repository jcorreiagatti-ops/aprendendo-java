package exercicios.exercicios_estrutura_poo.inicio.exercicios_praticos;
import java.util.Scanner;

/* Leia três notas decimais e mostre a média. Escolha com cuidado o tipo das variáveis */

public class Exercicio03 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        double nota1;
        double nota2;
        double nota3;

        System.out.println("Insira a primeira nota: ");
        nota1 = leitor.nextDouble();

        System.out.println("Insira a segunda nota: ");
        nota2 = leitor.nextDouble();

        System.out.println("Insira a terceira nota: ");
        nota3 = leitor.nextDouble();

        double media = (nota1 + nota2 + nota3) / 3;

        System.out.println("Média das notas: " + media);
    }
}
