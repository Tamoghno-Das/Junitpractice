package com.example.suite;

import com.example.Calculator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SubTest {
    @Test
    @DisplayName("Substraction test for calculator")
    void SubTest() {
        Calculator calculator = new Calculator();
        assertEquals(10, calculator.sub(20, 10));

    }
}
