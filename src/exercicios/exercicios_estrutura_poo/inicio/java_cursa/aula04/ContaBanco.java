package exercicios.exercicios_estrutura_poo.inicio.java_cursa.aula04;

public class ContaBanco {
    public int numConta;
    protected String tipo;
    private String dono;
    private float saldo;
    private boolean status;

    public void estadoAtual() {
        System.out.println("---------------------------");
        System.out.println("Conta: " + this.getNumConta());
        System.out.println("Tipo: " + this.getTipo());
        System.out.println("Dono: " + this.getDono());
        System.out.println("Saldo: " + this.getSaldo());
        System.out.println("Status: " + this.getStatus());
    }

    public void abrirConta(String t) {
        this.setTipo(t);
        this.setStatus(true);

        if (t == "CC") {
            this.setSaldo(50);
        } else if (t == "CP") {
            this.setSaldo(150);
        }
        System.out.println("Conta aberta com sucesso!!");
    }

    public void fecharConta() {
        if(this.getSaldo() > 0) {
            System.out.println("Conta com dinheiro, conta não pode ser fechada!");
        } else if(this.getSaldo() < 0) {
            System.out.println("Conta está com saldo negativo!");
        } else {
            setStatus(false);
            System.out.println("Conta Fechada com sucesso");
        }

    }

    public void depositar(float v) {
        if (this.getStatus()) {
            this.setSaldo(this.getSaldo() + v);
        } else {
            System.out.println("ERRO, CONTA FECHADA!!");
        }
    }

    public void sacar(float v) {
        if (this.getStatus()) {
            if(v <= this.getSaldo()) {
                this.setSaldo(this.getSaldo() - v);
                System.out.println("Saque realizado na conta de " + this.getDono());
            } else{
                System.out.println("Saldo Insuficiente");
            }
        } else {
            System.out.println("Impossível realizar o saque!!");
        }
    }

    public void pagarMensal() {
        int v = 0;

        if (this.getTipo() == "CC") {
            v = 12;
        } else if (this.getTipo() == "CP") {
            v = 20;
        }
        if (this.getStatus()) {
            if (this.getSaldo() > v) {
                this.setSaldo(this.getSaldo() - v);
                System.out.println("Pagamento feito com sucesso");
            } else {
                System.out.println("Saldo Insuficiente");
            }
        } else {
            System.out.println("Impossível pagar");
        }

    }

    public ContaBanco() {
        this.setSaldo(0);
        this.setStatus(false);
    }

    public int getNumConta() {
        return this.numConta;
    }

    public void setNumConta(int n) {
        this.numConta = n;
    }

    public String getTipo() {
        return this.tipo;
    }

    public void setTipo(String t) {
        this.tipo = t;
    }

    public String getDono() {
        return this.dono;
    }

    public void setDono(String d) {
        this.dono = d;
    }

    public float getSaldo() {
        return this.saldo;
    }

    public void setSaldo(float s) {
        this.saldo = s;
    }

    public boolean getStatus() {
        return this.status;
    }

    public void setStatus(boolean s) {
        this.status = s;
    }

}
