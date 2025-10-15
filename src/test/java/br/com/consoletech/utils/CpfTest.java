package br.com.consoletech.utils;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CpfTest {

    @Test
    void deveAceitarCpfValido() {
        Cpf cpf = new Cpf("39053344705");
        assertEquals("390.533.447-05", cpf.format());
        assertEquals("39053344705", cpf.value());
    }

    @Test
    void deveRejeitarCpfComTamanhoErrado() {
        Exception exception = assertThrows (IllegalArgumentException.class, () -> {
            new Cpf("12345");
        });

        assertEquals("CPF deve ter 11 dígitos.", exception.getMessage());
    }

    @Test
    void deveRejeitarCpfInvalido() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Cpf("11111111111");
        });

        assertEquals("CPF inválido.", exception.getMessage());
    }

    @Test
    void deveAceitarCpfComPontuacao() {
        Cpf cpf = new Cpf("390.533.447-05");
        assertEquals("39053344705", cpf.value());
        assertEquals("390.533.447-05", cpf.format());
    }
}
