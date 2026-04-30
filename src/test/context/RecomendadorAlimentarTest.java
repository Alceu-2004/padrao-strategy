package context;

import model.Usuario;
import org.junit.jupiter.api.Test;
import strategy.DietFitnessStrategy;

import static org.junit.jupiter.api.Assertions.*;

public class RecomendadorAlimentarTest {

    @Test
    void deveExecutarEstrategiaSelecionada() {
        Usuario usuario = new Usuario("Teste", 80, 1.80);
        RecomendadorAlimentar recomendador = new RecomendadorAlimentar();

        recomendador.setStrategy(new DietFitnessStrategy());

        assertDoesNotThrow(() -> recomendador.recomendarDieta(usuario));
    }

    @Test
    void deveAvisarQuandoNaoHaEstrategia() {
        Usuario usuario = new Usuario("Teste", 80, 1.80);
        RecomendadorAlimentar recomendador = new RecomendadorAlimentar();

        assertDoesNotThrow(() -> recomendador.recomendarDieta(usuario));
    }
}