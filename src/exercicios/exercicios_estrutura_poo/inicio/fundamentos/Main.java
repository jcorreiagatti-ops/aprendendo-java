package exercicios.exercicios_estrutura_poo.inicio.fundamentos;

public class Main {

    public static void test() {
        System.out.println("Teste");
    }

    public static void main(String[] args) {
        Carro meuCarro = new Sandero();
        Carro meuCarro2 = new Mobi();

        SerVivo serVivo = new Humano();
        serVivo.respirar();
        serVivo.dormir();

        meuCarro.acelerar();
        meuCarro2.acelerar();
    }
}