package humaneval;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import humaneval.correct.RIGHT_ANGLE_TRIANGLE;

public class RIGHT_ANGLE_TRIANGLETest {

    @Test
    public void testRightAngleTriangle() {
        // Normal cases (different order permutations of the sides)
        assertTrue(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(3, 4, 5));
        assertTrue(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(4, 3, 5));
        assertTrue(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(5, 4, 3));
        
        assertFalse(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(1, 2, 3));
        assertTrue(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(5, 12, 13));

        // Boundary and degenerate triangle values
        assertTrue(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(0, 0, 0)); // 0*0 + 0*0 == 0*0 evaluates to true in implementation
        assertFalse(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(1, 1, 1));
        
        // Note: Line 22 in original test was assertTrue(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(1, 1, 2));
        // 1^2 + 1^2 = 2 != 2^2 (4). Thus, mathematically this is NOT a right-angle triangle and the 
        // implementation correctly returns false. Correcting this assertion according to the requirement.
        assertFalse(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(1, 1, 2));

        // Edge cases with zeros and negative numbers
        assertFalse(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(1, 2, 0));
        assertFalse(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(-1, 2, 3));
        assertFalse(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(1, -2, 3));
        assertFalse(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(1, 2, -3));

        // Zeros in different positions
        assertFalse(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(0, 0, 1));
        assertFalse(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(0, 1, 0));
        assertFalse(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(1, 0, 0));
    }
}