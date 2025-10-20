package br.com.alura.codechella.model.entities.usuario;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

class UsuarioTest {

    @Test
    public void naoDeveCadastrarUsuarioComCpfInvalido() {

        Assertions.assertThrows(IllegalArgumentException.class, () -> new Usuario("223335998-98",
                "Alexandre", LocalDate.parse("1978-12-25"), "ale@ale.com"));

        Assertions.assertThrows(IllegalArgumentException.class, () -> new Usuario(null,
                "Alexandre", LocalDate.parse("1978-12-25"), "ale@ale.com"));

        Assertions.assertThrows(IllegalArgumentException.class, () -> new Usuario("21246578875",
                "Alexandre", LocalDate.parse("1978-12-25"), "ale@ale.com"));

    }

    @Test
    public void naoDeveCadastrarUsuarioComEmailInvalido(){
        Assertions.assertThrows(IllegalArgumentException.class, () -> new Usuario("212.465.788-75",
                "Alexandre", LocalDate.parse("1978-12-25"), "ale-ale.com"));
    }
}