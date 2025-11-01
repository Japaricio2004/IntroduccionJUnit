package pe.usil.isw3;
/**
 * japar
 */

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculadoraTest {

    @Test
    @DisplayName("Prueba de suma")
    void testSuma() {
        Calculadora calc = new Calculadora();
        assertEquals(5, calc.sumar(2, 3));
    }

    @Test
    @DisplayName("Prueba de resta")
    void testResta() {
        Calculadora calc = new Calculadora();
        assertEquals(1, calc.restar(3, 2));
    }

    @Test
    @DisplayName("Prueba de multiplicación")
    void testMultiplicacion() {
        Calculadora calc = new Calculadora();
        assertEquals(6, calc.multiplicar(2, 3));
    }

    @Test
    @DisplayName("Prueba de división")
    void testDivision() {
        Calculadora calc = new Calculadora();
        assertEquals(2.5, calc.dividir(5, 2), 1e-9);
    }

    @Test
    @DisplayName("Dividir entre cero lanza excepción")
    void testDivisionPorCero() {
        Calculadora calc = new Calculadora();
        assertThrows(IllegalArgumentException.class, () -> calc.dividir(10, 0));
    }
}
