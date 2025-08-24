package testegpt;

// Abstração: só define o que toda conta deve ter
public abstract class Conta {
    private String titular;
    private double saldo;

    public Conta(String titular, double saldoInicial) {
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    // Encapsulamento → getters e setters
    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    protected void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    // Abstração: cada conta vai implementar seu jeito de sacar
    public abstract void sacar(double valor);

    // Método comum (todas herdam)
    public void depositar(double valor) {
        saldo += valor;
        System.out.println(titular + " depositou R$" + valor);
    }
}
