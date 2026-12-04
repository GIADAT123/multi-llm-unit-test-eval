package humaneval;

import humaneval.correct.MAX_ELEMENT;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MAX_ELEMENTTest {

    @Test
    public void testMaxElement() {
        MAX_ELEMENT maxElement = new MAX_ELEMENT();
        
        // Normal cases
        List<Integer> normalList = Arrays.asList(1, 2, 3, 4, 5);
        assertEquals(5, maxElement.max_element(normalList));
        
        // Boundary values
        List<Integer> boundaryList = Arrays.asList(Integer.MAX_VALUE, Integer.MAX_VALUE - 1, Integer.MAX_VALUE - 2);
        assertEquals(Integer.MAX_VALUE, maxElement.max_element(boundaryList));
        
        // Edge case: empty list
        List<Integer> emptyList = Collections.emptyList();
        assertEquals(0, maxElement.max_element(emptyList));
        
        // Edge case: list with one element
        List<Integer> singleElementList = Collections.singletonList(10);
        assertEquals(10, maxElement.max_element(singleElementList));
        
        // Negative numbers
        List<Integer> negativeList = Arrays.asList(-5, -10, -3, -2);
        assertEquals(-1, maxElement.max_element(negativeList));
    }
}