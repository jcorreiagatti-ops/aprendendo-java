public class Main {

    public static void test() {
        System.out.println("Teste");
    }


    public static void main(String[] args) {
        Carro meuCarro = new Carro("Fusca");
        Carro meuCarro2 = new Carro("Sandero");
        Carro meuCarro3 = new Carro("Gol");

        String result = meuCarro.acelerar();
        meuCarro2.acelerar();

        System.out.println(result);
    }
}