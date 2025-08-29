package loiane.conta;

public class TesteConta {
    public static void main(String[] args) {
        Contato contato1 = new Contato();
        contato1.telefones = new String[2];



        contato1.nome = "joao";
        contato1.email = "eu@bol.com.br";
        contato1.telefones[0] = "414254";
        contato1.telefones[1] = "414253";

        System.out.println(contato1.telefones[0]+ " " + contato1.telefones[1]);


//        for (int i = 0; i < ; i++) {
//
//        }


    }
}

