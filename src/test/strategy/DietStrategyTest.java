package strategy;

import model.Usuario;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DietStrategyTest {

    private final Usuario usuario = new Usuario("Teste", 70, 1.70);

    @Test
    void deveRetornarDietaFitness() {
        DietStrategy strategy = new DietFitnessStrategy();
        String resultado = strategy.recomendar(usuario);

        assertTrue(resultado.contains("Frango"));
    }

    @Test
    void deveRetornarDietaEconomica() {
        DietStrategy strategy = new DietEconomicaStrategy();
        String resultado = strategy.recomendar(usuario);

        assertTrue(resultado.contains("Arroz"));
    }

    @Test
    void deveRetornarDietaVegana() {
        DietStrategy strategy = new DietVeganaStrategy();
        String resultado = strategy.recomendar(usuario);

        assertTrue(resultado.contains("tofu"));
    }

    @Test
    void deveRetornarDietaCalorica() {
        DietStrategy strategy = new DietCaloricaStrategy();
        String resultado = strategy.recomendar(usuario);

        assertTrue(resultado.contains("calorias"));
    }
}