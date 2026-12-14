package exercicios.exercicios_estrutura_poo.inicio.fundamentos;

public class Humano extends SerVivo{
    public Humano() {
        super(24,"marcos");
    }
    @Override
    public void respirar() {
        System.out.println(this.idade + this.nome);
        System.out.println("Inalando e exalando CO2");
    }
}
