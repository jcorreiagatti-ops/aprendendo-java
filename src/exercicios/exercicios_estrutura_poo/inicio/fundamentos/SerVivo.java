package exercicios.exercicios_estrutura_poo.inicio.fundamentos;

public abstract class SerVivo {
    protected int idade;
    protected String nome;

    public SerVivo(int idade, String nome) {
        this.idade = idade;
        this.nome = nome;
    }

    public abstract void respirar();

    public void dormir() {
        System.out.println("Dormindo...");
    };

}
