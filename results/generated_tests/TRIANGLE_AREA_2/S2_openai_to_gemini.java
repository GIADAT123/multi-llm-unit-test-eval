package humaneval;

import humaneval.correct.TRIANGLE_AREA_2;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TRIANGLE_AREA_2Test {

    @Test
    void computesAreasForCommonTriangles() {
        assertEquals(6.00, TRIANGLE_AREA_2.triangle_area_2(3, 4, 5), 0.0);
        assertEquals(12.00, TRIANGLE_AREA_2.triangle_area_2(5, 5, 6), 0.0);
        assertEquals(43.30, TRIANGLE_AREA_2.triangle_area_2(10, 10, 10), 0.0);
    }

    @Test
    void roundsAreaToTwoDecimalPlacesHalfUp() {
        // A 3-4-5 triangle has an exact area of 6; scaling all sides by 1.01
        // produces an area of 6.1206, which rounds to 6.12.
        assertEquals(6.12, TRIANGLE_AREA_2.triangle_area_2(3.03, 4.04, 5.05), 0.0);
    }

    @Test
    void rejectsDegenerateAndImpossibleTriangles() {
        assertEquals(-1.0, TRIANGLE_AREA_2.triangle_area_2(1, 2, 3), 0.0);
        assertEquals(-1.0, TRIANGLE_AREA_2.triangle_area_2(1, 3, 2), 0.0);
        assertEquals(-1.0, TRIANGLE_AREA_2.triangle_area_2(3, 1, 2), 0.0);
        assertEquals(-1.0, TRIANGLE_AREA_2.triangle_area_2(1, 2, 10), 0.0);
    }

    @Test
    void acceptsValuesJustInsideTheTriangleBoundary() {
        // Using Heron's formula for sides (2, 2, 3.99):
        // s = (2 + 2 + 3.99) / 2 = 3.995
        // s - a = 1.995, s - b = 1.995, s - c = 0.005
        // area = sqrt(3.995 * 1.995 * 1.995 * 0.005) ≈ 0.281... -> rounds to 0.28
        assertEquals(0.28, TRIANGLE_AREA_2.triangle_area_2(2, 2, 3.99), 0.0);
    }

    @Test
    void rejectsZeroAndNegativeSideLengths() {
        assertEquals(-1.0, TRIANGLE_AREA_2.triangle_area_2(0, 1, 1), 0.0);
        assertEquals(-1.0, TRIANGLE_AREA_2.triangle_area_2(-1, 2, 2), 0.0);
        assertEquals(-1.0, TRIANGLE_AREA_2.triangle_area_2(2, -1, 2), 0.0);
        assertEquals(-1.0, TRIANGLE_AREA_2.triangle_area_2(2, 2, -1), 0.0);
    }

    @Test
    void supportsSmallAndFractionalValidSideLengths() {
        // Equilateral triangle with side 1: area = sqrt(3)/4 ≈ 0.4330... -> 0.43
        assertEquals(0.43, TRIANGLE_AREA_2.triangle_area_2(1, 1, 1), 0.0);
        
        // Triangle with sides 1.5, 1.5, 2:
        // s = (1.5 + 1.5 + 2) / 2 = 2.5
        // area = sqrt(2.5 * 1.0 * 1.0 * 0.5) = sqrt(1.25) ≈ 1.1180... -> 1.12
        assertEquals(1.12, TRIANGLE_AREA_2.triangle_area_2(1.5, 1.5, 2), 0.0);
    }
}