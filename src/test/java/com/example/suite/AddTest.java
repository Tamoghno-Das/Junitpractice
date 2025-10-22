package com.example.suite;

import com.example.Calculator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AddTest {
    @Test
    @DisplayName("Adding Employee Test")
    public void addTest()
    {
        Calculator calculator = new Calculator();
        assertEquals(30, calculator.add(10, 20));
    }

}
