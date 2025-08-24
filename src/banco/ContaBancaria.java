package banco;

public class ContaBancaria {

    private String titular;
    private double saldo;




    public ContaBancaria() {
    }

    public ContaBancaria(String titular) {
        this.titular = titular;
        this.saldo = 0;
    }




    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

}
