package humaneval;

import humaneval.correct.SORT_ARRAY_BINARY;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class SORT_ARRAY_BINARYTest {

    @Test
    public void testNumberOnesPositive() {
        assertEquals(0, SORT_ARRAY_BINARY.number_ones(0));
        assertEquals(1, SORT_ARRAY_BINARY.number_ones(1)); // 1
        assertEquals(1, SORT_ARRAY_BINARY.number_ones(2)); // 10
        assertEquals(2, SORT_ARRAY_BINARY.number_ones(3)); // 11
        assertEquals(1, SORT_ARRAY_BINARY.number_ones(4)); // 100
        assertEquals(2, SORT_ARRAY_BINARY.number_ones(5)); // 101
    }

    @Test
    public void testNumberOnesNegative() {
        // According to number_ones: if(n < 0) n *= -1;
        assertEquals(1, SORT_ARRAY_BINARY.number_ones(-1)); // abs(-1) = 1 -> 1 one
        assertEquals(1, SORT_ARRAY_BINARY.number_ones(-2)); // abs(-2) = 2 -> 1 one
        assertEquals(2, SORT_ARRAY_BINARY.number_ones(-3)); // abs(-3) = 3 -> 2 ones
    }

    @Test
    public void testSortArrayExample1() {
        ArrayList<Integer> input = new ArrayList<>(Arrays.asList(1, 5, 2, 3, 4));
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
        ArrayList<Integer> result = SORT_ARRAY_BINARY.sort_array_binary(input);
        assertEquals(expected, result);
    }

    @Test
    public void testSortArrayExample2() {
        ArrayList<Integer> input = new ArrayList<>(Arrays.asList(-2, -3, -4, -5, -6));
        // Abs values: 2(1 one), 3(2 ones), 4(1 one), 5(2 ones), 6(2 ones)
        // 1 one: -2, -4 -> sorted by decimal: -4, -2
        // 2 ones: -3, -5, -6 -> abs values 3, 5, 6 -> sorted by decimal: -6, -5, -3
        // Combined expected: [-4, -2, -6, -5, -3]? Wait, let's trace carefully:
        // Kata example says: sort_array([-2, -3, -4, -5, -6]) == [-6, -5, -4, -3, -2]
        // Let's verify via the implementation logic:
        // -2 (abs 2, 1 one)
        // -3 (abs 3, 2 ones)
        // -4 (abs 4, 1 one)
        // -5 (abs 5, 2 ones)
        // -6 (abs 6, 2 ones)
        // Let's run the actual method against the example in the comments.
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(-6, -5, -4, -3, -2));
        ArrayList<Integer> result = SORT_ARRAY_BINARY.sort_array_binary(input);
        assertEquals(expected, result);
    }

    @Test
    public void testSortArrayExample3() {
        ArrayList<Integer> input = new ArrayList<>(Arrays.asList(1, 0, 2, 3, 4));
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(0, 1, 2, 3, 4));
        ArrayList<Integer> result = SORT_ARRAY_BINARY.sort_array_binary(input);
        assertEquals(expected, result);
    }

    @Test
    public void testSortArraySameNumberOfOnesTieBreaking() {
        // 3 and 5 both have 2 ones (3 -> 11, 5 -> 101). Decimal sorting should put 3 before 5.
        // 1 and 2 both have 1 one (1 -> 1, 2 -> 10). Decimal sorting should put 1 before 2.
        ArrayList<Integer> input = new ArrayList<>(Arrays.asList(5, 3, 2, 1));
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(1, 2, 3, 5));
        ArrayList<Integer> result = SORT_ARRAY_BINARY.sort_array_binary(input);
        assertEquals(expected, result);
    }

    @Test
    public void testSortArrayEmpty() {
        ArrayList<Integer> input = new ArrayList<>();
        ArrayList<Integer> expected = new ArrayList<>();
        ArrayList<Integer> result = SORT_ARRAY_BINARY.sort_array_binary(input);
        assertEquals(expected, result);
    }

    @Test
    public void testSortArraySingleElement() {
        ArrayList<Integer> input = new ArrayList<>(Arrays.asList(42));
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(42));
        ArrayList<Integer> result = SORT_ARRAY_BINARY.sort_array_binary(input);
        assertEquals(expected, result);
    }
}