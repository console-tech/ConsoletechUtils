package br.com.consoletech.utils;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CnpjTest {

    @Test
    void deveAceitarCnpjValido() {
        Cnpj cnpj = new Cnpj("11222333000181");
        assertEquals("11.222.333/0001-81", cnpj.format());
        assertEquals("11222333000181", cnpj.value());
    }

    @Test
    void deveAceitarCnpjComPontuacao() {
        Cnpj cnpj = new Cnpj("11.222.333/0001-81");
        assertEquals("11222333000181", cnpj.value());
        assertEquals("11.222.333/0001-81", cnpj.format());
    }

    @Test
    void deveRejeitarCnpjComTamanhoErrado() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Cnpj("12345678901");
        });
        assertEquals("CNPJ deve ter 14 dígitos.", exception.getMessage());
    }

    @Test
    void deveRejeitarCnpjInvalido() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Cnpj("11111111111111");
        });
        assertEquals("CNPJ inválido.", exception.getMessage());
    }

    @Test
    void deveRejeitarCnpjNuloOuVazio() {
        assertThrows(IllegalArgumentException.class, () -> new Cnpj(null));
        assertThrows(IllegalArgumentException.class, () -> new Cnpj(""));
    }
}
