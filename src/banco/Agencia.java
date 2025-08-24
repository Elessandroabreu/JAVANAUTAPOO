package banco;

import java.util.Scanner;

public class Agencia {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        ContaBancaria minhaConta = new ContaBancaria();


        System.out.println("Digite seu Nome: ");
        String nome = entrada.nextLine();
        minhaConta.setTitular(nome);

        System.out.println("Digite seu saldo: ");
        double saldo  = entrada.nextDouble();
        minhaConta.setSaldo(saldo);

//        minhaConta.setTitular("Seu nome é :" + minhaConta.getTitular());
//        minhaConta.setSaldo(minhaConta.getSaldo() + 100);

//        double saldoFinal = minhaConta.getSaldo();
        System.out.println(minhaConta.getTitular());
        System.out.println("O Saldo da sua conta é: R$ "+ minhaConta.getSaldo());

     ContaBancaria contaMinhaMae = new ContaBancaria("Maria");
        System.out.println("minhamae tem na conta " + contaMinhaMae.getSaldo());

    }
}
