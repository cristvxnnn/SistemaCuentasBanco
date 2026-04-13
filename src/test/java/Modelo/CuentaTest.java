/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author crstc
 */
public class CuentaTest {
    
    @Test
    public void testConsignar() {
        Cuenta cuenta = new CuentaAhorros(1, "Juan", 1000, new Fecha(1,1,2020));
        cuenta.consignar(500);
        assertEquals(1500, cuenta.getSaldo());
    }

    @Test
    public void testRetiroAhorrosExitoso() {
        Cuenta cuenta = new CuentaAhorros(1, "Juan", 1000, new Fecha(1,1,2020));
        boolean resultado = cuenta.retirar(500);
        assertTrue(resultado);
        assertEquals(500, cuenta.getSaldo());
    }

    @Test
    public void testRetiroAhorrosFallido() {
        Cuenta cuenta = new CuentaAhorros(1, "Juan", 1000, new Fecha(1,1,2020));
        boolean resultado = cuenta.retirar(2000);
        assertFalse(resultado);
        assertEquals(1000, cuenta.getSaldo());
    }

    @Test
    public void testRetiroCorrienteConSobregiro() {
        Cuenta cuenta = new CuentaCorriente(1, "Pedro", 1000, new Fecha(1,1,2020), 500);
        boolean resultado = cuenta.retirar(1200);
        assertTrue(resultado);
        assertEquals(-200, cuenta.getSaldo());
    }

    @Test
    public void testRetiroCorrienteExcedeSobregiro() {
        Cuenta cuenta = new CuentaCorriente(1, "Pedro", 1000, new Fecha(1,1,2020), 500);
        boolean resultado = cuenta.retirar(2000);
        assertFalse(resultado);
        assertEquals(1000, cuenta.getSaldo());
    }

    @Test
    public void testRetiroForzado() {
        CuentaCorriente cuenta = new CuentaCorriente(1, "Pedro", 1000, new Fecha(1,1,2020), 500);
        boolean resultado = cuenta.retirar(3000, true);
        assertTrue(resultado);
        assertEquals(-2000, cuenta.getSaldo());
    }
    @Test
public void testFlujoCompleto() {
    Cuenta cuenta = new CuentaCorriente(1, "Luis", 1000, new Fecha(1,1,2020), 500);
    
    cuenta.consignar(500); // 1500
    cuenta.retirar(1000);  // 500
    
    assertEquals(500, cuenta.getSaldo());
}
}
