package projetos;

public class CasaMain {
    public static void main(String[] args) {

        PlantaCasa casa = new PlantaCasa();

        casa.numeroBanheiros = 2;
        casa.numeroQuartos = 3;
        casa.metragem = 10;
        casa.material = "Tijolo";
        casa.cor = "Cinza";

        casa.construir();
        casa.pintar();
        System.out.println("a metragem da casa é " + casa.somarMetragem());


        casa.mudarCorParede("Branco");

        casa.alterarConstrucao(50, 3,5,"Barro");

        PlantaCasa casaVizinho = new PlantaCasa();

        casaVizinho.metragem = 300;
        casaVizinho.cor = "VERMELHO";
        casaVizinho.material = "Ferro";

        casaVizinho.construir();
        casaVizinho.pintar();


    }
}