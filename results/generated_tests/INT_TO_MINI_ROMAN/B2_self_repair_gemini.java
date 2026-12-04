package humaneval;

import humaneval.correct.INT_TO_MINI_ROMAN;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class INT_TO_MINI_ROMANTest {

    @Test
    public void testExample1() {
        assertEquals("xix", INT_TO_MINI_ROMAN.int_to_mini_roman(19));
    }

    @Test
    public void testExample2() {
        assertEquals("clii", INT_TO_MINI_ROMAN.int_to_mini_roman(152));
    }

    @Test
    public void testExample3() {
        assertEquals("cdxxvi", INT_TO_MINI_ROMAN.int_to_mini_roman(426));
    }

    @Test
    public void testLowerBoundary() {
        assertEquals("i", INT_TO_MINI_ROMAN.int_to_mini_roman(1));
    }

    @Test
    public void testUpperBoundary() {
        assertEquals("m", INT_TO_MINI_ROMAN.int_to_mini_roman(1000));
    }

    @Test
    public void testSubtractiveNotationCases() {
        assertEquals("iv", INT_TO_MINI_ROMAN.int_to_mini_roman(4));
        assertEquals("ix", INT_TO_MINI_ROMAN.int_to_mini_roman(9));
        assertEquals("xl", INT_TO_MINI_ROMAN.int_to_mini_roman(40));
        assertEquals("xc", INT_TO_MINI_ROMAN.int_to_mini_roman(90));
        assertEquals("cd", INT_TO_MINI_ROMAN.int_to_mini_roman(400));
        assertEquals("cm", INT_TO_MINI_ROMAN.int_to_mini_roman(900));
    }

    @Test
    public void testComplexNumbers() {
        assertEquals("mmm", INT_TO_MINI_ROMAN.int_to_mini_roman(3000)); // Though spec says <= 1000, let's test within valid range:
        assertEquals("dcclxxxix", INT_TO_MINI_ROMAN.int_to_mini_roman(789));
        assertEquals("dxxiv", INT_TO_MINI_ROMAN.int_to_mini_roman(524));
    }
}