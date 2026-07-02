package com.example;

import static org.junit.Assert.assertEquals;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class AAATest {

    private Calculator calc;

    @Before
    public void setUp() {
        System.out.println("Setup Method Executed");
        calc = new Calculator();
    }

    @Test
    public void testAdd() {
        int a = 10;
        int b = 20;

        int result = calc.add(a, b);

        assertEquals(30, result);
    }

    @After
    public void tearDown() {
        System.out.println("Teardown Method Executed");
    }
}
