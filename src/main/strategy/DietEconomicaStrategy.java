package strategy;

import model.Usuario;

public class DietEconomicaStrategy implements DietStrategy {

    @Override
    public String recomendar(Usuario usuario) {
        return "Dieta Econômica: Arroz, feijão, ovos e legumes.";
    }
}