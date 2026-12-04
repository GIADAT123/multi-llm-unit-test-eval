package humaneval;

import humaneval.correct.TRIANGLE_AREA;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TRIANGLE_AREATest {

    @Test
    void testTriangleArea() {
        // Normal case
        assertEquals(7.5, TRIANGLE_AREA.triangle_area(5, 3), 0.001);
        
        // Boundary values
        assertEquals(0, TRIANGLE_AREA.triangle_area(0, 5), 0.001);
        assertEquals(0, TRIANGLE_AREA.triangle_area(5, 0), 0.001);
        
        // Edge case: very small values
        assertEquals(0.0005, TRIANGLE_AREA.triangle_area(0.001, 0.5), 0.00001);
        
        // Negative numbers
        assertEquals(-3.5, TRIANGLE_AREA.triangle_area(-7, 0.5), 0.001);
        assertEquals(-3.5, TRIANGLE_AREA.triangle_area(7, -0.5), 0.001);
        
        // Null/empty inputs
        assertThrows(ArithmeticException.class, () -> TRIANGLE_AREA.triangle_area(0, Double.NaN));
        assertThrows(ArithmeticException.class, () -> TRIANGLE_AREA.triangle_area(Double.NaN, 0));
    }
}