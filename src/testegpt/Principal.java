package testegpt;

public class Principal {
    public static void main(String[] args) {
        Conta conta1 = new ContaCorrente("João", 1000);
        Conta conta2 = new ContaPoupanca("Maria", 500);

        conta1.depositar(200);
        conta2.depositar(300);

        conta1.sacar(400); // usa regra da ContaCorrente
        conta2.sacar(700); // usa regra da ContaPoupança

        System.out.println("Saldo João: R$" + conta1.getSaldo());
        System.out.println("Saldo Maria: R$" + conta2.getSaldo());
    }
}
