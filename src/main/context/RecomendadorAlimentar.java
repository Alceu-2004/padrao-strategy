package context;

import model.Usuario;
import strategy.DietStrategy;

public class RecomendadorAlimentar {

    private DietStrategy strategy;

    public void setStrategy(DietStrategy strategy) {
        this.strategy = strategy;
    }

    public void recomendarDieta(Usuario usuario) {
        if (strategy == null) {
            System.out.println("Nenhuma estratégia definida!");
            return;
        }

        String resultado = strategy.recomendar(usuario);
        System.out.println("Recomendação para " + usuario.getNome() + ":");
        System.out.println(resultado);
    }
}