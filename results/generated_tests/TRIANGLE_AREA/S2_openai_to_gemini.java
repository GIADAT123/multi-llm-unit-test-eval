package humaneval;

import humaneval.correct.TRIANGLE_AREA;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TRIANGLE_AREATest {

    @Test
    void computesDocumentedExample() {
        assertEquals(7.5, TRIANGLE_AREA.triangle_area(5, 3), 0.0);
    }

    @Test
    void computesAreaForVariousPositiveDimensions() {
        assertEquals(6.0, TRIANGLE_AREA.triangle_area(4, 3), 0.0);
        assertEquals(0.5, TRIANGLE_AREA.triangle_area(1, 1), 0.0);
        assertEquals(25.0, TRIANGLE_AREA.triangle_area(10, 5), 0.0);
    }

    @Test
    void returnsZeroWhenEitherDimensionIsZero() {
        assertEquals(0.0, TRIANGLE_AREA.triangle_area(0, 5), 0.0);
        assertEquals(0.0, TRIANGLE_AREA.triangle_area(5, 0), 0.0);
        assertEquals(0.0, TRIANGLE_AREA.triangle_area(0, 0), 0.0);
    }

    @Test
    void handlesNegativeDimensionsAccordingToTheFormula() {
        assertEquals(-7.5, TRIANGLE_AREA.triangle_area(-5, 3), 0.0);
        assertEquals(-7.5, TRIANGLE_AREA.triangle_area(5, -3), 0.0);
        assertEquals(7.5, TRIANGLE_AREA.triangle_area(-5, -3), 0.0);
    }

    @Test
    void supportsFractionalDimensions() {
        assertEquals(0.375, TRIANGLE_AREA.triangle_area(1.5, 0.5), 0.0);
        assertEquals(0.0625, TRIANGLE_AREA.triangle_area(0.25, 0.5), 0.0);
    }
}