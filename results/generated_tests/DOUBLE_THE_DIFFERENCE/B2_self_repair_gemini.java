package humaneval;

import humaneval.correct.DOUBLE_THE_DIFFERENCE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DOUBLE_THE_DIFFERENCETest {

    @Test
    public void testExample1() {
        double[] input = {1.0, 3.0, 2.0, 0.0};
        assertEquals(10, DOUBLE_THE_DIFFERENCE.double_the_difference(input));
    }

    @Test
    public void testExample2() {
        double[] input = {-1.0, -2.0, 0.0};
        assertEquals(0, DOUBLE_THE_DIFFERENCE.double_the_difference(input));
    }

    @Test
    public void testExample3() {
        double[] input = {9.0, -2.0};
        assertEquals(81, DOUBLE_THE_DIFFERENCE.double_the_difference(input));
    }

    @Test
    public void testExample4() {
        double[] input = {0.0};
        assertEquals(0, DOUBLE_THE_DIFFERENCE.double_the_difference(input));
    }

    @Test
    public void testEmptyList() {
        double[] input = {};
        assertEquals(0, DOUBLE_THE_DIFFERENCE.double_the_difference(input));
    }

    @Test
    public void testNonIntegersAreIgnored() {
        double[] input = {1.5, 3.1, 2.7, 5.0};
        // 1.5 and 3.1 are not integers. 2.7 is not an integer. 
        // 5.0 is an integer, odd, and >= 0 -> 5 * 5 = 25.
        assertEquals(25, DOUBLE_THE_DIFFERENCE.double_the_difference(input));
    }

    @Test
    public void testNegativeOddNumbersAreIgnored() {
        double[] input = {-1.0, -3.0, -5.0};
        assertEquals(0, DOUBLE_THE_DIFFERENCE.double_the_difference(input));
    }

    @Test
    public void testEvenNumbersAreIgnored() {
        double[] input = {2.0, 4.0, 6.0, 8.0};
        assertEquals(0, DOUBLE_THE_DIFFERENCE.double_the_difference(input));
    }

    @Test
    public void testMixedValidAndInvalidInputs() {
        // 3 -> 9
        // -3 -> ignored (negative)
        // 4.5 -> ignored (not integer)
        // 5 -> 25
        // 0 -> ignored (even)
        // -1 -> ignored (negative)
        double[] input = {3.0, -3.0, 4.5, 5.0, 0.0, -1.0};
        assertEquals(34, DOUBLE_THE_DIFFERENCE.double_the_difference(input));
    }

    @Test
    public void testBoundaryZeroValue() {
        // Tests d_int == 0 to kill ConditionalsBoundaryMutator (>= vs >)
        // 0 is even, so it should be ignored and not added as an odd number.
        double[] input = {0.0};
        assertEquals(0, DOUBLE_THE_DIFFERENCE.double_the_difference(input));
    }
}