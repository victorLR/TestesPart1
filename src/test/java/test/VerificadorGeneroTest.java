package test;

import main.VerificadorGenero;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class VerificadorGeneroTest {

    @Test
    void deveRetornarTrueQuandoForSomenteMulheres() {
        List<String> nomes = List.of("Ana", "Maria", "Juliana");

        boolean resultado = VerificadorGenero.somenteMulheres(nomes);

        assertTrue(resultado);
    }

    @Test
    void deveRetornarFalseQuandoHouverHomemNaLista() {
        List<String> nomes = List.of("Ana", "Maria", "Carlos");

        boolean resultado = VerificadorGenero.somenteMulheres(nomes);

        assertFalse(resultado);
    }
}
