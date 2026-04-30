package strategy;

import model.Usuario;

public interface DietStrategy {
    String recomendar(Usuario usuario);
}