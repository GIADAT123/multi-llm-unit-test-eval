package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import humaneval.correct.INCR_LIST;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

public class INCR_LISTTest {

    @Test
    public void testIncrListNormalCase() {
        List<Integer> input = new ArrayList<>();
        input.add(1);
        input.add(2);
        input.add(3);
        List<Integer> expected = new ArrayList<>();
        expected.add(2);
        expected.add(3);
        expected.add(4);
        assertEquals(expected, INCR_LIST.incr_list(input));
    }

    @Test
    public void testIncrListBoundaryValues() {
        List<Integer> input = new ArrayList<>();
        // In Java, Integer.MAX_VALUE + 1 overflows to Integer.MIN_VALUE due to wrap-around
        input.add(Integer.MAX_VALUE);
        input.add(Integer.MIN_VALUE);
        List<Integer> expected = new ArrayList<>();
        expected.add(Integer.MIN_VALUE);
        expected.add(Integer.MIN_VALUE + 1);
        assertEquals(expected, INCR_LIST.incr_list(input));
    }

    @Test
    public void testIncrListEdgeCases() {
        List<Integer> input = new ArrayList<>();
        input.add(0);
        input.add(-1);
        List<Integer> expected = new ArrayList<>();
        expected.add(1);
        expected.add(0);
        assertEquals(expected, INCR_LIST.incr_list(input));
    }

    @Test
    public void testIncrListEmptyInput() {
        List<Integer> input = new ArrayList<>();
        assertEquals(input, INCR_LIST.incr_list(input));
    }

    @Test
    public void testIncrListNullInput() {
        assertThrows(NullPointerException.class, () -> INCR_LIST.incr_list(null));
    }
}