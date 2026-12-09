package com.iescastelar.tests;

import org.junit.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import com.iescastelar.Calculadora;

class CalculadoraTest {
    final Calculadora calculadora = new Calculadora();

    @Test // Avisa al compilador que lo siguiente es un test
    void sumarDosNumerosPositivos() {
        assertEquals(5, calculadora.sumar(2, 3));
    }

}
