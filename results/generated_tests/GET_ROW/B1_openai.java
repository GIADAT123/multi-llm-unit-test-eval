package humaneval;

import humaneval.correct.GET_ROW;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class GET_ROWTest {

    private ArrayList<ArrayList<Integer>> rows(Integer[]... values) {
        ArrayList<ArrayList<Integer>> result = new ArrayList<>();
        for (Integer[] row : values) {
            result.add(new ArrayList<>(Arrays.asList(row)));
        }
        return result;
    }

    private void assertCoordinates(ArrayList<GET_ROW.Tuple> actual, int[][] expected) {
        assertEquals(expected.length, actual.size());
        for (int i = 0; i < expected.length; i++) {
            assertEquals(expected[i][0], actual.get(i).x);
            assertEquals(expected[i][1], actual.get(i).y);
        }
    }

    @Test
    void findsMatchesAcrossRowsInRowOrderAndReverseColumnOrder() {
        ArrayList<ArrayList<Integer>> input = rows(
                new Integer[]{4, 7, 4, 2},
                new Integer[]{7, 4},
                new Integer[]{4, 4, 7}
        );

        assertCoordinates(GET_ROW.get_row(input, 4), new int[][]{
                {0, 2}, {0, 0}, {1, 1}, {2, 1}, {2, 0}
        });
    }

    @Test
    void returnsEmptyListWhenThereAreNoMatches() {
        assertTrue(GET_ROW.get_row(rows(
                new Integer[]{1, 2},
                new Integer[]{3, 4}
        ), 9).isEmpty());
    }

    @Test
    void returnsEmptyListForEmptyOuterList() {
        assertTrue(GET_ROW.get_row(new ArrayList<>(), 1).isEmpty());
    }

    @Test
    void handlesEmptyRows() {
        ArrayList<ArrayList<Integer>> input = rows(
                new Integer[]{},
                new Integer[]{5},
                new Integer[]{}
        );

        assertCoordinates(GET_ROW.get_row(input, 5), new int[][]{{1, 0}});
    }

    @Test
    void handlesSingleElementAndBoundaryColumns() {
        ArrayList<ArrayList<Integer>> input = rows(
                new Integer[]{8},
                new Integer[]{1, 8, 2}
        );

        assertCoordinates(GET_ROW.get_row(input, 8), new int[][]{{0, 0}, {1, 1}});
    }

    @Test
    void findsNegativeValues() {
        ArrayList<ArrayList<Integer>> input = rows(
                new Integer[]{-3, -1, -3},
                new Integer[]{0, -3}
        );

        assertCoordinates(GET_ROW.get_row(input, -3), new int[][]{
                {0, 2}, {0, 0}, {1, 1}
        });
    }

    @Test
    void handlesIntegerBoundaryValues() {
        ArrayList<ArrayList<Integer>> input = rows(
                new Integer[]{Integer.MIN_VALUE, 0, Integer.MAX_VALUE},
                new Integer[]{Integer.MAX_VALUE, Integer.MIN_VALUE}
        );

        assertCoordinates(GET_ROW.get_row(input, Integer.MIN_VALUE), new int[][]{
                {0, 0}, {1, 1}
        });
        assertCoordinates(GET_ROW.get_row(input, Integer.MAX_VALUE), new int[][]{
                {0, 2}, {1, 0}
        });
    }

    @Test
    void comparesIntegerValuesRatherThanObjectIdentity() {
        ArrayList<ArrayList<Integer>> input = new ArrayList<>();
        input.add(new ArrayList<>(Arrays.asList(new Integer(1000), new Integer(1000))));

        assertCoordinates(GET_ROW.get_row(input, new Integer(1000)), new int[][]{
                {0, 1}, {0, 0}
        });
    }

    @Test
    void nullOuterListThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> GET_ROW.get_row(null, 1));
    }

    @Test
    void nullRowThrowsNullPointerException() {
        ArrayList<ArrayList<Integer>> input = new ArrayList<>();
        input.add(null);

        assertThrows(NullPointerException.class, () -> GET_ROW.get_row(input, 1));
    }

    @Test
    void nullElementThrowsNullPointerException() {
        ArrayList<ArrayList<Integer>> input = new ArrayList<>();
        input.add(new ArrayList<>(Arrays.asList((Integer) null)));

        assertThrows(NullPointerException.class, () -> GET_ROW.get_row(input, 1));
    }
}