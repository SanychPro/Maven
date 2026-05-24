package app;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
    Calculator calculator = new Calculator();

    @Test
    void add() {
        double result = calculator.add(5.0, 5.0);
        assertEquals(10.0, result);
    }

    @Test
    void minus() {
        double result = calculator.minus(10.0, 8.0);
        assertEquals(2.0, result);
    }

    @Test
    void multiply() {
        double result = calculator.multiply(3.0, 4.0);
        assertEquals(12.0, result);
    }

    @Test
    void divide() {
        double result = calculator.divide(10.0, 2.0);
        assertEquals(5.0, result);
    }
}