package testegpt;

public class ContaCorrente extends Conta {

    public ContaCorrente(String titular, double saldoInicial) {
        super(titular, saldoInicial);
    }

    @Override
    public void sacar(double valor) {
        if (getSaldo() >= valor) {
            setSaldo(getSaldo() - valor);
            System.out.println(getTitular() + " sacou R$" + valor + " da Conta Corrente");
        } else {
            System.out.println("Saldo insuficiente na Conta Corrente!");
        }
    }
}
