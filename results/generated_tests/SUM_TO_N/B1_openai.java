package humaneval;

import humaneval.correct.SUM_TO_N;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SUM_TO_NTest {

    @Test
    void sumsDocumentedValues() {
        assertEquals(465, SUM_TO_N.sum_to_n(30));
        assertEquals(5050, SUM_TO_N.sum_to_n(100));
        assertEquals(15, SUM_TO_N.sum_to_n(5));
        assertEquals(55, SUM_TO_N.sum_to_n(10));
        assertEquals(1, SUM_TO_N.sum_to_n(1));
    }

    @Test
    void handlesBoundaryAndSmallValues() {
        assertEquals(0, SUM_TO_N.sum_to_n(0));
        assertEquals(3, SUM_TO_N.sum_to_n(2));
        assertEquals(6, SUM_TO_N.sum_to_n(3));
    }

    @Test
    void handlesNegativeValuesAccordingToFormula() {
        assertEquals(0, SUM_TO_N.sum_to_n(-1));
        assertEquals(1, SUM_TO_N.sum_to_n(-2));
        assertEquals(3, SUM_TO_N.sum_to_n(-3));
    }

    @Test
    void handlesLargestNonOverflowingPositiveInput() {
        assertEquals(1_073_739_776, SUM_TO_N.sum_to_n(46_340));
    }
}