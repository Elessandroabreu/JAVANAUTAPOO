package projetos;

public class PlantaCasa {


    int metragem;
    int numeroQuartos;
    int numeroBanheiros;
    String cor;
    String material;

    public void construir() {
        System.out.println("Metragem " + metragem);
        System.out.println("Numero Quarto " + numeroQuartos);
        System.out.println("Numero Banheiro " + numeroBanheiros);
        System.out.println("Material " + material);
    }


    public void pintar() {
        System.out.println("A casa foi pintada de: " + cor);
    }

    public void mudarCorParede (String novaCor) {
        cor = novaCor;
        pintar();
    }

    public int somarMetragem() {
        return metragem * numeroBanheiros + numeroQuartos;

    }

    public void alterarConstrucao(int m, int nQ, int nB, String mT ){
        metragem = m;
        numeroQuartos = nQ;
        numeroBanheiros = nB;
        material = mT;
        construir();
    }

}
