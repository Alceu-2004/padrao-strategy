package strategy;

import model.Usuario;

public class DietVeganaStrategy implements DietStrategy {

    @Override
    public String recomendar(Usuario usuario) {
        return "Dieta Vegana: Grãos, tofu, vegetais e frutas.";
    }
}