package humaneval;

import humaneval.correct.FACTORIAL;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class FACTORIALTest {

    @Test
    void returnsExpectedValuesForExample() {
        assertEquals(Arrays.asList(1, 2, 6, 24, 15), FACTORIAL.factorial(5));
    }

    @Test
    void returnsExpectedValuesForOneAndTwo() {
        assertEquals(Arrays.asList(1), FACTORIAL.factorial(1));
        assertEquals(Arrays.asList(1, 2), FACTORIAL.factorial(2));
    }

    @Test
    void returnsExpectedValuesForOddAndEvenIndices() {
        assertEquals(
                Arrays.asList(1, 2, 6, 24, 15, 720, 28, 40320),
                FACTORIAL.factorial(8)
        );
    }

    @Test
    void returnsEmptyListForZero() {
        assertEquals(new ArrayList<>(), FACTORIAL.factorial(0));
    }

    @Test
    void returnsEmptyListForNegativeInput() {
        assertEquals(new ArrayList<>(), FACTORIAL.factorial(-3));
    }

    @Test
    void returnsIndependentMutableLists() {
        ArrayList<Integer> first = FACTORIAL.factorial(2);
        ArrayList<Integer> second = FACTORIAL.factorial(2);

        assertNotSame(first, second);
        first.add(99);
        assertEquals(Arrays.asList(1, 2), second);
    }
}