import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ResultadoAlunoTest {

    ResultadoAluno resultado = new ResultadoAluno();

    // DESAFIO 01 - Testes da média
    @Test
    public void testarMedia() {
        assertEquals(8.0, resultado.calcularMedia(8, 8));
        assertEquals(5.0, resultado.calcularMedia(4, 6));
        assertEquals(10.0, resultado.calcularMedia(10, 10));
    }

    // DESAFIO 02 - Testes da classificação
    @Test
    public void testarClassificacao() {
        assertEquals("Insuficiente", resultado.classificarDesempenho(4));
        assertEquals("Regular", resultado.classificarDesempenho(6));
        assertEquals("Bom", resultado.classificarDesempenho(8));
        assertEquals("Excelente", resultado.classificarDesempenho(9));
    }

    // Testes dos valores limites
    @Test
    public void testarLimites() {
        assertEquals("Insuficiente", resultado.classificarDesempenho(4.9));
        assertEquals("Regular", resultado.classificarDesempenho(5.0));
        assertEquals("Regular", resultado.classificarDesempenho(6.9));
        assertEquals("Bom", resultado.classificarDesempenho(7.0));
        assertEquals("Bom", resultado.classificarDesempenho(8.9));
        assertEquals("Excelente", resultado.classificarDesempenho(9.0));
    }

    // DESAFIO 03 - Testes de aprovação
    @Test
    public void testarAprovacao() {
        assertTrue(resultado.verificarAprovacao(7, 75, true));

        assertFalse(resultado.verificarAprovacao(6, 75, true));
        assertFalse(resultado.verificarAprovacao(7, 74, true));
        assertFalse(resultado.verificarAprovacao(7, 75, false));
        assertFalse(resultado.verificarAprovacao(6, 74, true));
        assertFalse(resultado.verificarAprovacao(6, 75, false));
        assertFalse(resultado.verificarAprovacao(7, 74, false));
        assertFalse(resultado.verificarAprovacao(6, 74, false));
    }
}
