package humaneval;

import humaneval.correct.TRIANGLE_AREA_2;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TRIANGLE_AREA_2Test {

    @Test
    public void testValidTriangleStandard() {
        // Example from comments: 3, 4, 5 -> Area 6.00
        double area = TRIANGLE_AREA_2.triangle_area_2(3, 4, 5);
        assertEquals(6.00, area, 0.001);
    }

    @Test
    public void testValidTriangleEquilateral() {
        // Equilateral triangle with side 4
        // s = 6, area = sqrt(6 * 2 * 2 * 2) = sqrt(48) = 6.9282... -> 6.93
        double area = TRIANGLE_AREA_2.triangle_area_2(4, 4, 4);
        assertEquals(6.93, area, 0.001);
    }

    @Test
    public void testValidTriangleDecimalSides() {
        double area = TRIANGLE_AREA_2.triangle_area_2(5.0, 5.0, 6.0);
        // s = 8, area = sqrt(8 * 3 * 3 * 2) = sqrt(144) = 12.00
        assertEquals(12.00, area, 0.001);
    }

    @Test
    public void testInvalidTriangleExample() {
        // Example from comments: 1, 2, 10 -> -1
        double area = TRIANGLE_AREA_2.triangle_area_2(1, 2, 10);
        assertEquals(-1.0, area, 0.001);
    }

    @Test
    public void testInvalidTriangleSumEqualToThirdSide() {
        // a + b == c
        double area = TRIANGLE_AREA_2.triangle_area_2(2, 3, 5);
        assertEquals(-1.0, area, 0.001);
    }

    @Test
    public void testInvalidTriangleSumEqualToSecondSidePermutation() {
        // a + c == b (specifically tests the second condition boundary)
        double area = TRIANGLE_AREA_2.triangle_area_2(2, 5, 3);
        assertEquals(-1.0, area, 0.001);
    }

    @Test
    public void testInvalidTriangleSumEqualToFirstSidePermutation() {
        // b + c == a (specifically tests the third condition boundary)
        double area = TRIANGLE_AREA_2.triangle_area_2(5, 2, 3);
        assertEquals(-1.0, area, 0.001);
    }

    @Test
    public void testInvalidTriangleSumLessThanThirdSide() {
        // a + b < c
        double area = TRIANGLE_AREA_2.triangle_area_2(1, 1, 3);
        assertEquals(-1.0, area, 0.001);
    }

    @Test
    public void testDegenerateTriangleZeroSides() {
        double area = TRIANGLE_AREA_2.triangle_area_2(0, 0, 0);
        assertEquals(-1.0, area, 0.001);
    }

    @Test
    public void testNegativeSides() {
        // Negative lengths cannot form a valid triangle
        double area = TRIANGLE_AREA_2.triangle_area_2(-3, 4, 5);
        assertEquals(-1.0, area, 0.001);
    }
}