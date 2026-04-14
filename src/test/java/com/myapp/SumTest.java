package com.myapp;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class SumTest {
    @BeforeAll
    static void setUpBeforeClass() throws Exception {
    }

    @Test
    void testAddPositiveNumbers() {
        sum s = new sum();
        assertEquals(5, s.add(2, 3));
    }

    @Test
    void testAddNegativeNumbers() {
        sum s = new sum();
        assertEquals(-5, s.add(-2, -3));
    }

    @Test
    void testAddWithZero() {
        sum s = new sum();
        assertEquals(7, s.add(7, 0));
    }

    @Test
    void testAddMixedNumbers() {
        sum s = new sum();
        assertEquals(1, s.add(3, -2));
    }
}