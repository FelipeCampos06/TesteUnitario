package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;



public class CalculadoraTeste {

    Calculadora calc = new Calculadora();

@Test
public void testeSomar() {

    assertEquals(8, calc.somar(5, 3));
}

@Test
public void testeSubtrir() {
    assertEquals(2, calc.subtrair(5, 3));
}

@Test
public void testeMultiplicar() {
    assertEquals(15, calc.multiplicar(5, 3));
}

@Test
public void testeDividir() {
    assertEquals(2, calc.dividir(6, 3));
}

@Test
public void testePotencia() {
    assertEquals(8, calc.potencia(2, 3));
}

}