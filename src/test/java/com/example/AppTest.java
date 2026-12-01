package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AppTest {

    App app = new App();

    @Test
    void testAddition() {
        assertEquals(30, app.add(10, 20));
    }

    @Test
    void testSubtraction() {
        assertEquals(10, app.subtract(20, 10));
    }

    @Test
    void testMultiplication() {
        assertEquals(200, app.multiply(20, 10));
    }

    @Test
    void testDivision() {
        assertEquals(2.0, app.divide(20, 10));
    }

    @Test
    void testDivisionByZero() {
        assertThrows(
            IllegalArgumentException.class,
            () -> app.divide(10, 0)
        );
    }
}
