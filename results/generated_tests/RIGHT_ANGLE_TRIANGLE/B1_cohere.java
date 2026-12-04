package humaneval;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import humaneval.correct.RIGHT_ANGLE_TRIANGLE;

public class RIGHT_ANGLE_TRIANGLETest {

    @Test
    public void testRightAngleTriangle() {
        // Normal cases
        assertTrue(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(3, 4, 5));
        assertFalse(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(1, 2, 3));
        assertTrue(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(5, 12, 13));

        // Boundary values
        assertTrue(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(0, 0, 0));
        assertFalse(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(1, 1, 1));
        assertTrue(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(1, 1, 2));

        // Edge cases
        assertFalse(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(1, 2, 0));
        assertFalse(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(-1, 2, 3));
        assertFalse(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(1, -2, 3));
        assertFalse(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(1, 2, -3));

        // Empty/null inputs
        assertFalse(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(0, 0, 1));
        assertFalse(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(0, 1, 0));
        assertFalse(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(1, 0, 0));
    }
}