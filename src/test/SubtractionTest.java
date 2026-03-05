import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import main.Subtraction;

public class SubtractionTest {
    @Test
    void testSubtract() {
        Subtraction sub = new Subtraction();
        assertEquals(5, sub.subtract(10, 5), "10 - 5 should be 5");
    }
}
