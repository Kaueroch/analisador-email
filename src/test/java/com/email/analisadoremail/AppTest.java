package com.email.analisadoremail;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AppTest {

    @Test
    void saudacaoIncluiONome() {
        assertEquals("Olá, Maven!", App.saudacao("Maven"));
    }
}
