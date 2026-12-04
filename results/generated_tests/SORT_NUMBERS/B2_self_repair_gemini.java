package humaneval;

import humaneval.correct.SORT_NUMBERS;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SORT_NUMBERSTest {

    @Test
    public void testSortNumbersNormalCase() {
        String input = "three one five";
        String expected = "one three five";
        assertEquals(expected, SORT_NUMBERS.sort_numbers(input));
    }

    @Test
    public void testSortNumbersSingleElement() {
        String input = "seven";
        String expected = "seven";
        assertEquals(expected, SORT_NUMBERS.sort_numbers(input));
    }

    @Test
    public void testSortNumbersAlreadySorted() {
        String input = "zero one two three four five six seven eight nine";
        String expected = "zero one two three four five six seven eight nine";
        assertEquals(expected, SORT_NUMBERS.sort_numbers(input));
    }

    @Test
    public void testSortNumbersReverseSorted() {
        String input = "nine eight seven six five four three two one zero";
        String expected = "zero one two three four five six seven eight nine";
        assertEquals(expected, SORT_NUMBERS.sort_numbers(input));
    }

    @Test
    public void testSortNumbersDuplicates() {
        String input = "four two four one two";
        String expected = "one two two four four";
        assertEquals(expected, SORT_NUMBERS.sort_numbers(input));
    }

    @Test
    public void testSortNumbersUnorderedMixed() {
        String input = "eight zero four three two";
        String expected = "zero two three four eight";
        assertEquals(expected, SORT_NUMBERS.sort_numbers(input));
    }
}