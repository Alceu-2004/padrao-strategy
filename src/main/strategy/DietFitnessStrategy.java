package strategy;

import model.Usuario;

public class DietFitnessStrategy implements DietStrategy {

    @Override
    public String recomendar(Usuario usuario) {
        return "Dieta Fitness: Frango, batata doce, ovos e vegetais.";
    }
}