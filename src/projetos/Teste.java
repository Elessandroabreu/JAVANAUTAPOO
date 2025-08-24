package projetos;

import java.util.ArrayList;
import java.util.List;

public class Teste {
    public static void main(String[] args) {


    List<String> produto = new ArrayList<>();

  produto.add("mamao");
  produto.add("pesho");
  produto.add("fruta");

  produto.forEach(produtos -> System.out.println("a fruta: " + produtos));


    }
}
