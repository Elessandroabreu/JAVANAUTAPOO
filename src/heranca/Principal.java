package heranca;

public class Principal {
    public static void main(String[] args) {

        Cachorro dog = new Cachorro();
        Galinha galinha = new Galinha();


        dog.latir();
        dog.comer(" frutas");
        dog.beberAgua();
        galinha.ciscar();
        galinha.comer("milho");

    }
}
