package main;

import java.util.List;

public class VerificadorGenero {

    public static boolean somenteMulheres(List<String> nomes) {
        List<String> nomesFemininos = List.of("Ana", "Maria", "Juliana");

        for (String nome : nomes) {
            if (!nomesFemininos.contains(nome)) {
                return false;
            }
        }
        return true;
    }
}
