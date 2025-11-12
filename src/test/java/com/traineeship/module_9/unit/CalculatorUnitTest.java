package com.traineeship.module_9.unit;

import com.traineeship.module_9.util.Calculator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculatorUnitTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    void add_shouldReturnSum_whenAddingTwoIntegers() {
        int result = calculator.add(5, 3);
        assertEquals(8, result);
    }
}

