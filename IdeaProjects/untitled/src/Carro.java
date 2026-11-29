public class Carro {
    String modelo;

    public static void main(String[] args) {
        System.out.println("testee");
    }

    public Carro(String modelo){
        this.modelo = modelo;
    }

    public String acelerar() {
        System.out.println("Acelerando o carro " + this.modelo);
        return "oi";
    }

}
