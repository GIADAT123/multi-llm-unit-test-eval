package humaneval;

import humaneval.correct.SEARCH;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SEARCHTest {

    @Test
    public void testExample1() {
        int[] input = {4, 1, 2, 2, 3, 1};
        assertEquals(2, SEARCH.search(input));
    }

    @Test
    public void testExample2() {
        int[] input = {1, 2, 2, 3, 3, 3, 4, 4, 4};
        assertEquals(3, SEARCH.search(input));
    }

    @Test
    public void testExample3() {
        int[] input = {5, 5, 4, 4, 4};
        assertEquals(-1, SEARCH.search(input));
    }

    @Test
    public void testSingleElementValid() {
        int[] input = {1};
        assertEquals(1, SEARCH.search(input));
    }

    @Test
    public void testSingleElementInvalid() {
        int[] input = {2};
        assertEquals(-1, SEARCH.search(input));
    }

    @Test
    public void testMultipleValidResultsChoosingGreatest() {
        int[] input = {1, 1, 1, 2, 2};
        assertEquals(2, SEARCH.search(input));
    }

    @Test
    public void testExactFrequencyMatch() {
        int[] input = {3, 3, 3};
        assertEquals(3, SEARCH.search(input));
    }

    @Test
    public void testHigherFrequencyThanValue() {
        int[] input = {2, 2, 2, 2};
        assertEquals(2, SEARCH.search(input));
    }

    @Test
    public void testBoundaryConditionExactMatchAndOffByOne() {
        // Specifically targets the ConditionalsBoundaryMutator on line 16:
        // `if (frq[i] >= i && frq[i] > 0)` vs `> i` or `> 0`.
        // Let's test a case where freq == value (boundary inclusive) vs freq == value - 1 (exclusive).
        // If boundary was mutated from `>=` to `>`, then `frq[i] == i` would fail.
        int[] input = {2, 2}; // value 2 appears 2 times (freq == 2, value == 2). 
        // frq[2] = 2, which satisfies frq[2] >= 2.
        assertEquals(2, SEARCH.search(input));
        
        // Also test a case where freq > 0 boundary is stressed (e.g. 0 occurrences, though array is positive).
        // And test value 1 appearing 1 time.
        int[] input1 = {1};
        assertEquals(1, SEARCH.search(input1));
    }
}