import ClassWork.Week2.Day9.MavenJunit.test.Calculator;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class TestCalculator {

    Calculator calculator;

    // Setup method: runs before each test
    @BeforeEach
    void setUp() { // built in method but we dont write override because we do that only for prod code
        calculator = new Calculator();
        System.out.println("Setup: Calculator instance created"); // appreciated if we use loggers
    }

    @Test
    void testAddition() {
        assertEquals(8, calculator.add(5, 3));
    }

    @Test
    void testSubtraction() {
        assertEquals(2, calculator.subtract(5, 3));
    }

    @Test
    void testMultiplication() {
        assertEquals(15, calculator.multiply(5, 3));
    }

    @Test
    void testDivision() {
        assertEquals(2, calculator.divide(10, 5));
    }

    @Test
    void testDivisionByZeroThrowsException() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            calculator.divide(10, 0);
        });
        assertEquals("Division by zero not allowed", exception.getMessage());
    }

    // Teardown method: runs after each method
    @AfterEach
    void tearDown() {
        calculator = null;
        System.out.println("Teardown: Calculator instance destroyed\n");
    }
}
