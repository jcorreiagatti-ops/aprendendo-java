package exercicios.exercicios_estrutura_poo.inicio.exercicios_praticos;
/* leia três notas int e mostre a média com decimais */

public class Exercicio08 {
    public static void main(String[] args) {
        int[] notas = {7, 8, 2};

        int soma = 0;

        for (int nota : notas) {
            soma+=nota;
        }

        int media = soma / notas.length;

        System.out.println("Média das notas: " + (double) media);
    }
}
