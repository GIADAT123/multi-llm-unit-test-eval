package humaneval;

import humaneval.correct.MAX_ELEMENT;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MAX_ELEMENTTest {

    @Test
    public void testNormalCasePositiveNumbers() {
        List<Integer> list = Arrays.asList(1, 2, 3, 2, 1);
        assertEquals(3, MAX_ELEMENT.max_element(list));
    }

    @Test
    public void testNormalCaseMixedNumbers() {
        List<Integer> list = Arrays.asList(5, -2, 9, 0, 3);
        assertEquals(9, MAX_ELEMENT.max_element(list));
    }

    @Test
    public void testAllNegativeNumbers() {
        List<Integer> list = Arrays.asList(-5, -2, -9, -1);
        assertEquals(-1, MAX_ELEMENT.max_element(list));
    }

    @Test
    public void testSingleElementList() {
        List<Integer> list = Collections.singletonList(42);
        assertEquals(42, MAX_ELEMENT.max_element(list));
    }

    @Test
    public void testFirstElementIsMax() {
        List<Integer> list = Arrays.asList(10, 5, 2, 8);
        assertEquals(10, MAX_ELEMENT.max_element(list));
    }

    @Test
    public void testLastElementIsMax() {
        List<Integer> list = Arrays.asList(1, 3, 5, 10);
        assertEquals(10, MAX_ELEMENT.max_element(list));
    }

    @Test
    public void testDuplicateMaxElements() {
        List<Integer> list = Arrays.asList(4, 7, 2, 7, 1);
        assertEquals(7, MAX_ELEMENT.max_element(list));
    }

    @Test
    public void testEqualElements() {
        // This targets the ConditionalsBoundaryMutator (e > m vs e >= m).
        // If 'e > m' is mutated to 'e >= m', encountering an element equal to the current max 
        // will update the max. While the value remains the same, strictly testing standard 
        // behavior or distinct sequences ensures robustness.
        List<Integer> list = Arrays.asList(5, 5, 5);
        assertEquals(5, MAX_ELEMENT.max_element(list));
    }
}