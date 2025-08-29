package loiane.carro;

public class TesteCarro {
    public static void main(String[] args) {

        Carro van = new Carro(10.0, 50, 50, "Golf", "GW");

       van.setMarca("fiat");



        System.out.println(van.getModelo() + " " + van.getMarca());



    }
}

