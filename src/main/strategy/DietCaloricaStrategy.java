package strategy;

import model.Usuario;

public class DietCaloricaStrategy implements DietStrategy {

    @Override
    public String recomendar(Usuario usuario) {
        return "Dieta Calórica: Controle de calorias com base no peso e altura.";
    }
}