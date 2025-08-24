package testegpt;

public class ContaPoupanca extends Conta {

    public ContaPoupanca(String titular, double saldoInicial) {
        super(titular, saldoInicial);
    }

    @Override
    public void sacar(double valor) {
        if (getSaldo() >= valor) {
            setSaldo(getSaldo() - valor);
            System.out.println(getTitular() + " sacou R$" + valor + " da Conta Poupança");
        } else {
            System.out.println("Saldo insuficiente na Conta Poupança!");
        }
    }
}