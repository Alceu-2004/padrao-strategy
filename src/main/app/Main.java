package app;

import context.RecomendadorAlimentar;
import model.Usuario;
import strategy.*;

public class Main {

    public static void main(String[] args) {

        Usuario usuario = new Usuario("Alceu", 75, 1.75);

        RecomendadorAlimentar recomendador = new RecomendadorAlimentar();

        // Estratégia Fitness
        recomendador.setStrategy(new DietFitnessStrategy());
        recomendador.recomendarDieta(usuario);

        System.out.println("----------------------");

        // Estratégia Econômica
        recomendador.setStrategy(new DietEconomicaStrategy());
        recomendador.recomendarDieta(usuario);

        System.out.println("----------------------");

        // Estratégia Vegana
        recomendador.setStrategy(new DietVeganaStrategy());
        recomendador.recomendarDieta(usuario);

        System.out.println("----------------------");

        // Estratégia Calórica
        recomendador.setStrategy(new DietCaloricaStrategy());
        recomendador.recomendarDieta(usuario);
    }
}