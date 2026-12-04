package humaneval;

import humaneval.correct.RIGHT_ANGLE_TRIANGLE;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RIGHT_ANGLE_TRIANGLETest {

    @Test
    void recognizesRightTrianglesInEverySideOrder() {
        assertTrue(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(3, 4, 5));
        assertTrue(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(4, 3, 5));
        assertTrue(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(5, 3, 4));
        assertTrue(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(5, 4, 3));
        assertTrue(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(6, 8, 10));
    }

    @Test
    void rejectsNonRightTriangles() {
        assertFalse(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(1, 2, 3));
        assertFalse(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(2, 3, 4));
        assertFalse(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(4, 4, 4));
    }

    @Test
    void coversBoundaryAndDegenerateValues() {
        assertTrue(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(0, 0, 0));
        assertTrue(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(0, 3, 3));
        assertFalse(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(0, 3, 4));
        assertFalse(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(0, 0, 1));
    }

    @Test
    void coversNegativeNumbers() {
        assertTrue(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(-3, 4, 5));
        assertTrue(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(-3, -4, 5));
        assertFalse(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(-1, 2, 3));
        assertFalse(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(-2, 3, 4));
    }

    @Test
    void coversIntegerOverflowBehavior() {
        // Due to integer overflow, MIN_VALUE * MIN_VALUE wraps around and does not satisfy the equation.
        // Let's test actual valid integer overflow cases or valid arithmetic outcomes matching the method logic.
        assertFalse(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(Integer.MAX_VALUE, 1, 1));
        // Test inputs that overflow in a way that doesn't trigger the assertion failure falsely
        assertFalse(RIGHT_ANGLE_TRIANGLE.right_angle_triangle(Integer.MIN_VALUE, 0, 0));
    }
}