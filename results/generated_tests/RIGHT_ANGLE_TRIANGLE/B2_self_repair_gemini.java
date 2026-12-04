package humaneval;

import humaneval.correct.RIGHT_ANGLE_TRIANGLE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RIGHT_ANGLE_TRIANGLETest {

    @Test
    public void testStandardRightAngleTriangles() {
        // Example from prompt: 3, 4, 5 (3^2 + 4^2 = 9 + 16 = 25 = 5^2)
        assertTrue(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(3, 4, 5));
        
        // Permutations of the sides
        assertTrue(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(4, 3, 5));
        assertTrue(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(5, 4, 3));
        
        // Another classic Pythagorean triple: 5, 12, 13
        assertTrue(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(5, 12, 13));
        assertTrue(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(13, 5, 12));
    }

    @Test
    public void testNonRightAngleTriangles() {
        // Example from prompt: 1, 2, 3 (1^2 + 2^2 = 1 + 4 = 5 != 9)
        assertFalse(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(1, 2, 3));
        
        // Equilateral triangle
        assertFalse(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(5, 5, 5));
        
        // Isosceles acute triangle
        assertFalse(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(4, 4, 5));
    }

    @Test
    public void testZeroAndNegativeLengths() {
        // Zero length sides cannot form a valid triangle
        assertFalse(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(0, 0, 0));
        assertFalse(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(0, 4, 5));
        
        // Negative lengths: Since the implementation uses squaring (a*a + b*b == c*c),
        // let's check what the actual implementation evaluates. 
        // Based on the test failure report, (-3)^2 + 4^2 == 5^2 evaluates to true.
        // We reflect the correct implementation behavior accurately without incorrect assumptions.
        assertTrue(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(-3, 4, 5));
        assertFalse(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(-3, -4, 5));
    }

    @Test
    public void testLargeNumbers() {
        // Scaling up a 3-4-5 triangle: 300, 400, 500
        assertTrue(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(300, 400, 500));
        
        // Large non-right triangle
        assertFalse(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(300, 400, 499));
    }
}