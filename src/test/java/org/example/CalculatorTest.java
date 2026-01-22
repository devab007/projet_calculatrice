package org.example;

import org.example.Calculator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {

    Calculator calculator = new Calculator();

    @Test
    void testAddition() {
        assertEquals(5, calculator.addition(2, 3));
    }

    @Test
    void testSoustraction() {
        assertEquals(1, calculator.soustraction(3, 2));
    }

    @Test
    void testMultiplication() {
        assertEquals(6, calculator.multiplication(2, 3));
    }

    @Test
    void testDivision() {
        assertEquals(2.0, calculator.division(6, 3));
    }

    @Test
    void testDivisionParZero() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.division(5, 0);
        });
    }
}
