package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import humaneval.correct.TRIANGLE_AREA_2;

public class TRIANGLE_AREA_2Test {

    @Test
    public void testTriangleAreaValidTriangle() {
        assertEquals(6.00, TRIANGLE_AREA_2.triangle_area_2(3, 4, 5), 0.01);
    }

    @Test
    public void testTriangleAreaInvalidTriangle() {
        assertEquals(-1, TRIANGLE_AREA_2.triangle_area_2(1, 2, 10));
    }

    @Test
    public void testTriangleAreaBoundaryValues() {
        // Sides of length 0 do not form a valid triangle according to triangle inequality (0 + 0 <= 0), so it returns -1
        assertEquals(-1.0, TRIANGLE_AREA_2.triangle_area_2(0, 0, 0));
        
        // Equilateral triangle of 1s is valid (1 + 1 > 1)
        assertEquals(0.43, TRIANGLE_AREA_2.triangle_area_2(1, 1, 1), 0.01);
        
        // Isosceles valid triangle
        assertEquals(0.97, TRIANGLE_AREA_2.triangle_area_2(1, 2, 2), 0.01);
    }

    @Test
    public void testTriangleAreaEdgeCases() {
        // Degenerate triangles (sum of two sides equals the third) should return -1
        assertEquals(-1, TRIANGLE_AREA_2.triangle_area_2(1, 1, 2));
        assertEquals(-1, TRIANGLE_AREA_2.triangle_area_2(1, 1, 3));
        assertEquals(-1, TRIANGLE_AREA_2.triangle_area_2(2, 2, 4));
        assertEquals(-1, TRIANGLE_AREA_2.triangle_area_2(3, 3, 6));
    }

    @Test
    public void testTriangleAreaNegativeNumbers() {
        assertEquals(-1, TRIANGLE_AREA_2.triangle_area_2(-1, 2, 3));
        assertEquals(-1, TRIANGLE_AREA_2.triangle_area_2(1, -2, 3));
        assertEquals(-1, TRIANGLE_AREA_2.triangle_area_2(1, 2, -3));
        assertEquals(-1, TRIANGLE_AREA_2.triangle_area_2(-3, -4, -5));
    }
}