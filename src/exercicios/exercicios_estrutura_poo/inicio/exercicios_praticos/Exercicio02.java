package exercicios.exercicios_estrutura_poo.inicio.exercicios_praticos;

/*Declare duas variáveis int, a e b, com valores diferentes, e troque o conteúdo entre elas.
 Mostre os valores antes e depois.*/

public class Exercicio02 {
    public static void main(String[] args) {
        int a = 0;
        int b = 1;
        int variavelAuxiliar;

        variavelAuxiliar = a;
        a = b;
        b = variavelAuxiliar;

        System.out.println("A: " + a + "\nB: " + b);
    }
}
