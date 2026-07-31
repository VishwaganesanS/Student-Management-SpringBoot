package com.student.studentmanagement.util;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class CalculatorTest {

    Calculator calculator = new Calculator();

    // Addition
    @Test
    void testAddition() {
        assertEquals(30, calculator.add(10, 20));
    }

    // Subtraction
    @Test
    void testSubtraction() {
        assertEquals(10, calculator.subtract(30, 20));
    }

    // Multiply
    @Test
    void testMultiplication() {
        assertEquals(50, calculator.multiply(10, 5));
    }

    // Division
    @Test
    void testDivision() {
        assertEquals(5, calculator.divide(20, 4));
    }

    // Not Equal
    @Test
    void testNotEquals() {
        assertNotEquals(100, calculator.add(10, 20));
    }

    // It is true
    @Test
    void testTrue() {
        assertTrue(calculator.add(10, 20) == 30);
    }

    // it is false
    @Test
    void testFalse() {
        assertFalse(calculator.subtract(30, 20) == 100);
    }

    // gets NULL
    @Test
    void testNull() {
        Calculator cal = null;
        assertNull(cal);
    }

    // it should not be NULL
    @Test
    void testNotNull() {
        Calculator cal = new Calculator();
        assertNotNull(cal);
    }

    // throws exception
    @Test
    void testDivisionByZero() {

        assertThrows(ArithmeticException.class, () -> {
            calculator.divide(10, 0);
        });

    }

    // wont throw any exception
    @Test
    void testDoesNotThrow() {

        assertDoesNotThrow(() -> {
            calculator.divide(20, 4);
        });

    }

    // asserts into one place
    @Test
    void testAllAssertions() {

        assertAll(

                () -> assertEquals(30, calculator.add(10, 20)),

                () -> assertEquals(10, calculator.subtract(30, 20)),

                () -> assertEquals(50, calculator.multiply(10, 5)),

                () -> assertEquals(5, calculator.divide(20, 4))

        );

    }

}