package humaneval;

import humaneval.correct.SEARCH;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SEARCHTest {

    @Test
    public void testExample1() {
        int[] input = {4, 1, 2, 2, 3, 1};
        // frequencies: 1:2, 2:2, 3:1, 4:1
        // valid: 1 (freq 2 >= 1), 2 (freq 2 >= 2)
        // greatest valid: 2
        assertEquals(2, SEARCH.search(input));
    }

    @Test
    public void testExample2() {
        int[] input = {1, 2, 2, 3, 3, 3, 4, 4, 4};
        // frequencies: 1:1, 2:2, 3:3, 4:3
        // valid: 1 (freq 1>=1), 2 (freq 2>=2), 3 (freq 3>=3)
        // greatest valid: 3
        assertEquals(3, SEARCH.search(input));
    }

    @Test
    public void testExample3() {
        int[] input = {5, 5, 4, 4, 4};
        // frequencies: 4:3, 5:2
        // valid: none (4 has freq 3 < 4, 5 has freq 2 < 5)
        assertEquals(-1, SEARCH.search(input));
    }

    @Test
    public void testSingleElementValid() {
        int[] input = {1};
        // frequency of 1 is 1, which is >= 1
        assertEquals(1, SEARCH.search(input));
    }

    @Test
    public void testSingleElementInvalid() {
        int[] input = {2};
        // frequency of 2 is 1, which is < 2
        assertEquals(-1, SEARCH.search(input));
    }

    @Test
    public void testMultipleValidResultsChoosingGreatest() {
        // Numbers that satisfy freq >= value:
        // 1 appears 3 times (3 >= 1)
        // 2 appears 2 times (2 >= 2)
        // Greatest is 2
        int[] input = {1, 1, 1, 2, 2};
        assertEquals(2, SEARCH.search(input));
    }

    @Test
    public void testExactFrequencyMatch() {
        // Value 3 appears exactly 3 times
        int[] input = {3, 3, 3};
        assertEquals(3, SEARCH.search(input));
    }

    @Test
    public void testHigherFrequencyThanValue() {
        // Value 2 appears 4 times (4 >= 2)
        int[] input = {2, 2, 2, 2};
        assertEquals(2, SEARCH.search(input));
    }
}