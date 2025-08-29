package loiane.carro;

public class Carro {
    private String marca;
    private String modelo;
    private int numPassageiros;
    private double capCombustivel;
    private double consumoCombustivel;

    public Carro() {}

    public Carro(double consumoCombustivel, double capCombustivel, int numPassageiros, String modelo, String marca) {
        this.consumoCombustivel = consumoCombustivel;
        this.capCombustivel = capCombustivel;
        this.numPassageiros = numPassageiros;
        this.modelo = modelo;
        this.marca = marca;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getNumPassageiros() {
        return numPassageiros;
    }

    public void setNumPassageiros(int numPassageiros) {
        this.numPassageiros = numPassageiros;
    }

    public double getCapCombustivel() {
        return capCombustivel;
    }

    public void setCapCombustivel(double capCombustivel) {
        this.capCombustivel = capCombustivel;
    }

    public double getConsumoCombustivel() {
        return consumoCombustivel;
    }

    public void setConsumoCombustivel(double consumoCombustivel) {
        this.consumoCombustivel = consumoCombustivel;
    }




    void exibirAutonomia() {
        System.out.println("o consumo de combustivel é" + consumoCombustivel * capCombustivel + "km");
    }

    double obterAutonomia() {
        System.out.println("Metodo autonomia foi chamado");
        return consumoCombustivel * capCombustivel;
    }

    double calcularCombustivel(double km) {
        double qtdcombustivel = km / consumoCombustivel;
        return qtdcombustivel;

    }

}
