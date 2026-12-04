package humaneval;

import humaneval.correct.TRIANGLE_AREA;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TRIANGLE_AREATest {

    @Test
    public void testNormalCase() {
        // Given in prompt: triangle_area(5, 3) -> 7.5
        assertEquals(7.5, TRIANGLE_AREA.triangle_area(5.0, 3.0), 1e-5);
    }

    @Test
    public void testAnotherNormalCase() {
        assertEquals(10.0, TRIANGLE_AREA.triangle_area(4.0, 5.0), 1e-5);
    }

    @Test
    public void testZeroSideOrHeight() {
        assertEquals(0.0, TRIANGLE_AREA.triangle_area(0.0, 5.0), 1e-5);
        assertEquals(0.0, TRIANGLE_AREA.triangle_area(5.0, 0.0), 1e-5);
        assertEquals(0.0, TRIANGLE_AREA.triangle_area(0.0, 0.0), 1e-5);
    }

    @Test
    public void testDecimalValues() {
        assertEquals(3.125, TRIANGLE_AREA.triangle_area(2.5, 2.5), 1e-5);
    }

    @Test
    public void testNegativeValues() {
        // While geometric triangles don't have negative sides, the method performs simple arithmetic: a * h / 2.0
        assertEquals(-7.5, TRIANGLE_AREA.triangle_area(-5.0, 3.0), 1e-5);
        assertEquals(-7.5, TRIANGLE_AREA.triangle_area(5.0, -3.0), 1e-5);
        assertEquals(7.5, TRIANGLE_AREA.triangle_area(-5.0, -3.0), 1e-5);
    }

    @Test
    public void testLargeValues() {
        double side = 1e6;
        double height = 2e6;
        assertEquals(1e12, TRIANGLE_AREA.triangle_area(side, height), 1e-5);
    }
}