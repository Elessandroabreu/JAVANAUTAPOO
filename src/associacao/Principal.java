package associacao;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Principal {
    public static void main(String[] args) {


        Carro carro = new Carro(1000);

        carro.mostrarCilindradas();

        Funcionario Joao = new Funcionario("Joao");
        Funcionario Joana = new Funcionario("Joana");
        Funcionario Mateus = new Funcionario("Mateus");

        List<Funcionario> listaFuncionario = new ArrayList<>();

        listaFuncionario.add(Joao);
        listaFuncionario.add(Joana);
        listaFuncionario.add(Mateus);



        Departamento ti = new Departamento("TI", listaFuncionario);
        ti.mostrarFuncionario();

        Departamento marketing = new Departamento("Marketing", Collections.emptyList());
        marketing.mostrarFuncionario();
    }
}
