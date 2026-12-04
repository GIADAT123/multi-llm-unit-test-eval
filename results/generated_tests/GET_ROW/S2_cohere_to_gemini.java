package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import humaneval.correct.GET_ROW;
import humaneval.correct.GET_ROW.Tuple;

public class GET_ROWTest {

    @Test
    public void testGetRowNormalCase() {
        ArrayList<ArrayList<Integer>> lst = new ArrayList<>();
        lst.add(new ArrayList<>(List.of(1, 2, 3)));
        lst.add(new ArrayList<>(List.of(4, 1, 6)));
        lst.add(new ArrayList<>(List.of(7, 8, 1)));

        ArrayList<Tuple> expected = new ArrayList<>();
        GET_ROW helper = new GET_ROW();
        expected.add(helper.new Tuple(0, 0));
        expected.add(helper.new Tuple(1, 1));
        expected.add(helper.new Tuple(2, 2));

        ArrayList<Tuple> result = GET_ROW.get_row(lst, 1);
        assertEquals(expected, result);
    }

    @Test
    public void testGetRowBoundaryValues() {
        ArrayList<ArrayList<Integer>> lst = new ArrayList<>();
        lst.add(new ArrayList<>(List.of(1, 2, 3)));
        lst.add(new ArrayList<>(List.of(4, 5, 3)));
        lst.add(new ArrayList<>(List.of(7, 8, 3)));

        ArrayList<Tuple> expected = new ArrayList<>();
        GET_ROW helper = new GET_ROW();
        expected.add(helper.new Tuple(0, 2));
        expected.add(helper.new Tuple(1, 2));
        expected.add(helper.new Tuple(2, 2));

        ArrayList<Tuple> result = GET_ROW.get_row(lst, 3);
        assertEquals(expected, result);
    }

    @Test
    public void testGetRowMultipleInSameRow() {
        ArrayList<ArrayList<Integer>> lst = new ArrayList<>();
        lst.add(new ArrayList<>(List.of(1, 1, 1)));
        lst.add(new ArrayList<>(List.of(4, 5, 6)));
        lst.add(new ArrayList<>(List.of(7, 8, 9)));

        ArrayList<Tuple> expected = new ArrayList<>();
        GET_ROW helper = new GET_ROW();
        // The source code loops j from lst.get(i).size() - 1 down to 0, 
        // meaning it finds occurrences from right to left (index 2 down to 0).
        expected.add(helper.new Tuple(0, 2));
        expected.add(helper.new Tuple(0, 1));
        expected.add(helper.new Tuple(0, 0));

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
    public void testGetRowNotFound() {
        ArrayList<ArrayList<Integer>> lst = new ArrayList<>();
        lst.add(new ArrayList<>(List.of(1, 2, 3)));
        
        ArrayList<Tuple> result = GET_ROW.get_row(lst, 99);
        assertTrue(result.isEmpty());
    }
}