package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

import humaneval.correct.GET_ROW;
import humaneval.correct.GET_ROW.Tuple;

public class GET_ROWTest {

    @Test
    public void testGetRowNormalCase() {
        ArrayList<ArrayList<Integer>> lst = new ArrayList<>();
        lst.add(new ArrayList<>(List.of(1, 2, 3)));
        lst.add(new ArrayList<>(List.of(4, 5, 6)));
        lst.add(new ArrayList<>(List.of(7, 8, 9)));

        ArrayList<Tuple> expected = new ArrayList<>();
        expected.add(new Tuple(0, 0));
        expected.add(new Tuple(1, 1));
        expected.add(new Tuple(2, 2));

        ArrayList<Tuple> result = GET_ROW.get_row(lst, 1);
        assertEquals(expected, result);
    }

    @Test
    public void testGetRowBoundaryValues() {
        ArrayList<ArrayList<Integer>> lst = new ArrayList<>();
        lst.add(new ArrayList<>(List.of(1, 2, 3)));
        lst.add(new ArrayList<>(List.of(4, 5, 6)));
        lst.add(new ArrayList<>(List.of(7, 8, 9)));

        ArrayList<Tuple> expected = new ArrayList<>();
        expected.add(new Tuple(0, 2));
        expected.add(new Tuple(1, 2));
        expected.add(new Tuple(2, 2));

        ArrayList<Tuple> result = GET_ROW.get_row(lst, 3);
        assertEquals(expected, result);
    }

    @Test
    public void testGetRowEdgeCase() {
        ArrayList<ArrayList<Integer>> lst = new ArrayList<>();
        lst.add(new ArrayList<>(List.of(1, 2, 3)));
        lst.add(new ArrayList<>(List.of(4, 5, 6)));
        lst.add(new ArrayList<>(List.of(7, 8, 9)));

        ArrayList<Tuple> expected = new ArrayList<>();
        expected.add(new Tuple(0, 0));
        expected.add(new Tuple(0, 1));
        expected.add(new Tuple(0, 2));

        ArrayList<Tuple> result = GET_ROW.get_row(lst, 1);
        assertEquals(expected, result);
    }

    @Test
    public void testGetRowEmptyInput() {
        ArrayList<ArrayList<Integer>> lst = new ArrayList<>();
        ArrayList<Tuple> result = GET_ROW.get_row(lst, 1);
        assertTrue(result.isEmpty());
    }

    @Test
    public void testGetRowNullInput() {
        ArrayList<ArrayList<Integer>> lst = null;
        ArrayList<Tuple> result = GET_ROW.get_row(lst, 1);
        assertTrue(result.isEmpty());
    }

    @Test
    public void testGetRowNegativeNumber() {
        ArrayList<ArrayList<Integer>> lst = new ArrayList<>();
        lst.add(new ArrayList<>(List.of(1, 2, 3)));
        lst.add(new ArrayList<>(List.of(4, 5, 6)));
        lst.add(new ArrayList<>(List.of(7, 8, 9)));

        ArrayList<Tuple> expected = new ArrayList<>();
        expected.add(new Tuple(0, 0));
        expected.add(new Tuple(0, 1));
        expected.add(new Tuple(1, 0));
        expected.add(new Tuple(1, 1));
        expected.add(new Tuple(2, 0));

        ArrayList<Tuple> result = GET_ROW.get_row(lst, -1);
        assertEquals(expected, result);
    }
}