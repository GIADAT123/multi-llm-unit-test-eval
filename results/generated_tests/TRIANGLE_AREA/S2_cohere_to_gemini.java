package humaneval;

import humaneval.correct.TRIANGLE_AREA;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TRIANGLE_AREATest {

    @Test
    void testTriangleArea() {
        // Normal case from specification
        assertEquals(7.5, TRIANGLE_AREA.triangle_area(5, 3), 0.001);
        
        // Boundary values (zero length or height)
        assertEquals(0.0, TRIANGLE_AREA.triangle_area(0, 5), 0.001);
        assertEquals(0.0, TRIANGLE_AREA.triangle_area(5, 0), 0.001);
        
        // Edge case: very small values (a * h / 2 = 0.001 * 0.5 / 2 = 0.00025)
        assertEquals(0.00025, TRIANGLE_AREA.triangle_area(0.001, 0.5), 0.00001);
        
        // Negative numbers (mathematically valid in this implementation)
        assertEquals(-3.5, TRIANGLE_AREA.triangle_area(-7, 0.5), 0.001);
        assertEquals(-3.5, TRIANGLE_AREA.triangle_area(7, -0.5), 0.001);
        
        // Floating point arithmetic with NaN and Infinity (Java handles these natively without throwing exceptions)
        assertTrue(Double.isNaN(TRIANGLE_AREA.triangle_area(0, Double.NaN)));
        assertTrue(Double.isNaN(TRIANGLE_AREA.triangle_area(Double.NaN, 0)));
        assertTrue(Double.isInfinite(TRIANGLE_AREA.triangle_area(Double.POSITIVE_INFINITY, 2)));
    }
}