package model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UsuarioTest {

    @Test
    void deveCriarUsuarioCorretamente() {
        Usuario usuario = new Usuario("Alceu", 75, 1.75);

        assertEquals("Alceu", usuario.getNome());
        assertEquals(75, usuario.getPeso());
        assertEquals(1.75, usuario.getAltura());
    }
}