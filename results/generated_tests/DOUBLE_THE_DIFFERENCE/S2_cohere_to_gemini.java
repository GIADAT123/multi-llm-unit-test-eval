package humaneval;

import humaneval.correct.DOUBLE_THE_DIFFERENCE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DOUBLE_THE_DIFFERENCETest {

    @Test
    void testDoubleTheDifference() {
        // Examples and requirements from documentation
        assertEquals(10, DOUBLE_THE_DIFFERENCE.double_the_difference(new double[]{1, 3, 2, 0}));
        assertEquals(0, DOUBLE_THE_DIFFERENCE.double_the_difference(new double[]{-1, -2, 0}));
        assertEquals(81, DOUBLE_THE_DIFFERENCE.double_the_difference(new double[]{9, -2}));
        assertEquals(0, DOUBLE_THE_DIFFERENCE.double_the_difference(new double[]{0}));
        assertEquals(0, DOUBLE_THE_DIFFERENCE.double_the_difference(new double[]{}));

        // Additional thorough test cases to cover branches (non-integers, negative odd numbers, etc.)
        // Non-integers should be ignored
        assertEquals(1, DOUBLE_THE_DIFFERENCE.double_the_difference(new double[]{1.5, 1.0}));
        
        // Negative odd numbers should be ignored (e.g., -3)
        assertEquals(0, DOUBLE_THE_DIFFERENCE.double_the_difference(new double[]{-3}));
        
        // Positive even numbers should be ignored
        assertEquals(0, DOUBLE_THE_DIFFERENCE.double_the_difference(new double[]{4, 6}));
        
        // Mixed valid and invalid inputs
        // 5^2 = 25 (1.1 is ignored, -5 is ignored, 2 is even and ignored)
        assertEquals(25, DOUBLE_THE_DIFFERENCE.double_the_difference(new double[]{5, 1.1, -5, 2}));
    }
}