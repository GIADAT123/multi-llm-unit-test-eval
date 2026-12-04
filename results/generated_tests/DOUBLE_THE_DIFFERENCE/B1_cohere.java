package humaneval;

import humaneval.correct.DOUBLE_THE_DIFFERENCE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DOUBLE_THE_DIFFERENCETest {

    @Test
    void testDoubleTheDifference() {
        assertEquals(10, DOUBLE_THE_DIFFERENCE.double_the_difference(new double[]{1, 3, 2, 0}));
        assertEquals(0, DOUBLE_THE_DIFFERENCE.double_the_difference(new double[]{-1, -2, 0}));
        assertEquals(81, DOUBLE_THE_DIFFERENCE.double_the_difference(new double[]{9, -2}));
        assertEquals(0, DOUBLE_THE_DIFFERENCE.double_the_difference(new double[]{0}));
        assertEquals(0, DOUBLE_THE_DIFFERENCE.double_the_difference(new double[]{}));
        assertEquals(0, DOUBLE_THE_DIFFERENCE.double_the_difference(null));
    }
}