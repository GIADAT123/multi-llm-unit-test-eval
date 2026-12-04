package humaneval;

import humaneval.correct.INTERSPERSE;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class INTERSPERSETest {

    @Test
    void emptyListReturnsEmptyList() {
        List<Integer> result = INTERSPERSE.intersperse(Collections.emptyList(), 7);
        assertNotNull(result, "Result should not be null even for empty input");
        assertTrue(result.isEmpty(), "Result should be empty");
    }

    @Test
    void singletonListIsUnchanged() {
        assertEquals(Arrays.asList(5), INTERSPERSE.intersperse(Arrays.asList(5), 9));
    }

    @Test
    void interspersesDelimiterBetweenMultipleNumbers() {
        assertEquals(
                Arrays.asList(1, 0, 2, 0, 3),
                INTERSPERSE.intersperse(Arrays.asList(1, 2, 3), 0)
        );
    }

    @Test
    void handlesNegativeNumbersAndDelimiter() {
        assertEquals(
                Arrays.asList(-3, -8, 0, -8, 4),
                INTERSPERSE.intersperse(Arrays.asList(-3, 0, 4), -8)
        );
    }

    @Test
    void handlesIntegerBoundaryValues() {
        assertEquals(
                Arrays.asList(Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE),
                INTERSPERSE.intersperse(Arrays.asList(Integer.MIN_VALUE, Integer.MAX_VALUE), Integer.MAX_VALUE)
        );
    }

    @Test
    void doesNotModifyInputList() {
        List<Integer> input = Arrays.asList(2, 4, 6);
        List<Integer> original = Arrays.asList(2, 4, 6);

        INTERSPERSE.intersperse(input, 1);

        assertEquals(original, input);
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> INTERSPERSE.intersperse(null, 1));
    }
}