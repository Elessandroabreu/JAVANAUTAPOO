package abstracao;

public class Principal {
    public static void main(String[] args) {
        Funcionario joao = new Funcionario("Rua joao rosa", "Sao Paulo", "2535","SC",
                "88708650", "elessandro","5112208", "desenvolvedor");

        Cliente joana = new Cliente("Rua joao rosa", "Sao", "2","Sp",
                "8870860", "joana");

        System.out.println(joao);
        joao.mostrarEndereco();

        System.out.println(joana);
        joana.mostrarEndereco();

    }
}
