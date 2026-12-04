package humaneval;

import humaneval.correct.GET_POSITIVE;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GET_POSITIVETest {

    @Test
    public void testGetPositive() {
        // Test with an empty list
        List<Integer> emptyList = new ArrayList<>();
        List<Integer> expectedEmpty = new ArrayList<>();
        assertEquals(expectedEmpty, GET_POSITIVE.get_positive(emptyList));

        // Test with a list containing only positive numbers
        List<Integer> positiveList = List.of(1, 2, 3, 4, 5);
        List<Integer> expectedPositive = List.of(1, 2, 3, 4, 5);
        assertEquals(expectedPositive, GET_POSITIVE.get_positive(positiveList));

        // Test with a list containing negative and positive numbers
        List<Integer> mixedList = List.of(-1, 0, 2, -3, 4, -5);
        List<Integer> expectedMixed = List.of(2, 4);
        assertEquals(expectedMixed, GET_POSITIVE.get_positive(mixedList));

        // Test with a list containing a single positive number
        List<Integer> singlePositive = List.of(1);
        List<Integer> expectedSingle = List.of(1);
        assertEquals(expectedSingle, GET_POSITIVE.get_positive(singlePositive));

        // Test with a list containing a single negative number
        List<Integer> singleNegative = List.of(-1);
        List<Integer> expectedEmptySingle = new ArrayList<>();
        assertEquals(expectedEmptySingle, GET_POSITIVE.get_positive(singleNegative));

        // Test with a list containing zero
        List<Integer> zeroList = List.of(0);
        List<Integer> expectedEmptyZero = new ArrayList<>();
        assertEquals(expectedEmptyZero, GET_POSITIVE.get_positive(zeroList));
    }
}