package humaneval;

import humaneval.correct.SORT_NUMBERS;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SORT_NUMBERSTest {

    @Test
    void sortsNumbersInAscendingNumericOrder() {
        assertEquals("one two three", SORT_NUMBERS.sort_numbers("three one two"));
    }

    @Test
    void sortsAllNumberWords() {
        assertEquals(
                "zero one two three four five six seven eight nine",
                SORT_NUMBERS.sort_numbers("nine eight seven six five four three two one zero")
        );
    }

    @Test
    void preservesRepeatedValues() {
        assertEquals("two two five five nine", SORT_NUMBERS.sort_numbers("five two nine five two"));
    }

    @Test
    void acceptsSingleNumber() {
        assertEquals("four", SORT_NUMBERS.sort_numbers("four"));
    }

    @Test
    void acceptsEmptyInput() {
        assertEquals("", SORT_NUMBERS.sort_numbers(""));
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> SORT_NUMBERS.sort_numbers(null));
    }

    @Test
    void unknownNumberWordThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> SORT_NUMBERS.sort_numbers("one ten"));
    }
}