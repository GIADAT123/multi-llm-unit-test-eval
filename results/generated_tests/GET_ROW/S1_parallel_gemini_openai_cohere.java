package humaneval;

import humaneval.correct.GET_ROW.Tuple;
import humaneval.correct.GET_ROW;
import java.util.ArrayList;
import java.util.Arrays;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GET_ROWTest {
    @Test
        public void test_gemini_0() {
            ArrayList<ArrayList<Integer>> lst = new ArrayList<>();
            lst.add(new ArrayList<>(Arrays.asList(1, 2, 3)));
            lst.add(new ArrayList<>(Arrays.asList(4, 5, 6)));
    
            ArrayList<Tuple> result = GET_ROW.get_row(lst, 9);
            assertTrue(result.isEmpty());
        }

    @Test
        public void test_gemini_1() {
            ArrayList<ArrayList<Integer>> lst = new ArrayList<>();
            ArrayList<Tuple> result = GET_ROW.get_row(lst, 5);
            assertTrue(result.isEmpty());
        }

    @Test
        public void test_gemini_2() {
            ArrayList<ArrayList<Integer>> lst = new ArrayList<>();
            lst.add(new ArrayList<>());
            lst.add(new ArrayList<>());
    
            ArrayList<Tuple> result = GET_ROW.get_row(lst, 5);
            assertTrue(result.isEmpty());
        }

    @Test
        public void test_gemini_3() {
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
        public void test_gemini_4() {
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
