package humaneval;

import humaneval.correct.GET_ROW;
import humaneval.correct.GET_ROW.Tuple;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class GET_ROWTest {

    @Test
    public void testNormalCaseMultipleOccurrences() {
        // [[1, 2, 3], [4, 1, 6], [7, 8, 1]] and searching for 1
        // The method searches each row from right to left (j from size-1 down to 0)
        // Row 0: 1 at index 2 (val 3), index 1 (val 2), index 0 (val 1) -> Tuple(0, 0)
        // Row 1: 1 at index 1 -> Tuple(1, 1)
        // Row 2: 1 at index 2 -> Tuple(2, 2)
        // Order added: Row 0 (j=0), Row 1 (j=1), Row 2 (j=2)
        // Wait, let's trace carefully:
        // j=2: lst.get(0).get(2) = 3 != 1
        // j=1: lst.get(0).get(1) = 2 != 1
        // j=0: lst.get(0).get(0) = 1 == 1 -> Tuple(0, 0)
        // Row 1: j=2 (6 != 1), j=1 (1 == 1 -> Tuple(1, 1)), j=0 (4 != 1)
        // Row 2: j=2 (1 == 1 -> Tuple(2, 2)), j=1 (8 != 1), j=0 (7 != 1)
        // Result should contain: Tuple(0, 0), Tuple(1, 1), Tuple(2, 2) in that order.

        ArrayList<ArrayList<Integer>> lst = new ArrayList<>();
        lst.add(new ArrayList<>(Arrays.asList(1, 2, 3)));
        lst.add(new ArrayList<>(Arrays.asList(4, 1, 6)));
        lst.add(new ArrayList<>(Arrays.asList(7, 8, 1)));

        ArrayList<Tuple> expected = new ArrayList<>();
        GET_ROW helper = new GET_ROW();
        expected.add(helper.new Tuple(0, 0));
        expected.add(helper.new Tuple(1, 1));
        expected.add(helper.new Tuple(2, 2));

        ArrayList<Tuple> result = GET_ROW.get_row(lst, 1);

        assertEquals(expected.size(), result.size());
        for (int i = 0; i < expected.size(); i++) {
            assertEquals(expected.get(i), result.get(i));
        }
    }

    @Test
    public void testElementNotFound() {
        ArrayList<ArrayList<Integer>> lst = new ArrayList<>();
        lst.add(new ArrayList<>(Arrays.asList(1, 2, 3)));
        lst.add(new ArrayList<>(Arrays.asList(4, 5, 6)));

        ArrayList<Tuple> result = GET_ROW.get_row(lst, 9);
        assertTrue(result.isEmpty());
    }

    @Test
    public void testEmptyList() {
        ArrayList<ArrayList<Integer>> lst = new ArrayList<>();
        ArrayList<Tuple> result = GET_ROW.get_row(lst, 5);
        assertTrue(result.isEmpty());
    }

    @Test
    public void testEmptyRows() {
        ArrayList<ArrayList<Integer>> lst = new ArrayList<>();
        lst.add(new ArrayList<>());
        lst.add(new ArrayList<>());

        ArrayList<Tuple> result = GET_ROW.get_row(lst, 5);
        assertTrue(result.isEmpty());
    }

    @Test
    public void testNegativeNumbersAndDuplicatesInSameRow() {
        // Row 0: [-5, 2, -5]
        // j=2: -5 == -5 -> Tuple(0, 2)
        // j=1: 2 != -5
        // j=0: -5 == -5 -> Tuple(0, 0)
        // Expected order: Tuple(0, 2), Tuple(0, 0) because inner loop goes right-to-left.
        ArrayList<ArrayList<Integer>> lst = new ArrayList<>();
        lst.add(new ArrayList<>(Arrays.asList(-5, 2, -5)));

        ArrayList<Tuple> expected = new ArrayList<>();
        GET_ROW helper = new GET_ROW();
        expected.add(helper.new Tuple(0, 2));
        expected.add(helper.new Tuple(0, 0));

        ArrayList<Tuple> result = GET_ROW.get_row(lst, -5);

        assertEquals(expected.size(), result.size());
        for (int i = 0; i < expected.size(); i++) {
            assertEquals(expected.get(i), result.get(i));
        }
    }

    @Test
    public void testTupleEqualsAndClassStructure() {
        GET_ROW helper = new GET_ROW();
        Tuple t1 = helper.new Tuple(1, 2);
        Tuple t2 = helper.new Tuple(1, 2);
        Tuple t3 = helper.new Tuple(2, 1);
        String notATuple = "Not a tuple";

        assertEquals(t1, t2);
        assertNotEquals(t1, t3);
        assertNotEquals(t1, notATuple);
    }
}