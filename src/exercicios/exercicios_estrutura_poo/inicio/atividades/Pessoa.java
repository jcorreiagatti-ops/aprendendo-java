package exercicios.exercicios_estrutura_poo.inicio.atividades;

public class Pessoa {
    public String nome;
    public int idade;
    private double peso;
    private double altura;

    public double calcularImc() {
        return getPeso() / Math.pow(getAltura(), 2);
    }

    public void classificarImc() {
        if (this.calcularImc() < 18.5) {
            System.out.println("Abaixo do peso");
        } else if (this.calcularImc() >= 18.5 && this.calcularImc() <= 24.9) {
            System.out.println("Peso normal");
        } else if (this.calcularImc() >= 25 && this.calcularImc() <=29.9 ) {
            System.out.println("Sobrepeso");
        }
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String n) {
        if (this.nome == null) {
            System.out.println("Nome não pode ser vazio!!");
        }
        this.nome = n;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int i) {
        if (getIdade() < 0 && getIdade() > 150) {
            System.out.println("Idade digitada inválida!!");
        }
        this.idade = i;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double p) {
        if (p <= 0) {
            System.out.println("Peso digitado inválido!!");
        } else {
            this.peso = p;
        }

    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double a) {
        if (getAltura() <= 0) {
            System.out.println("Altura digitada inválida!!");
        }
        this.altura = a;
    }
}
