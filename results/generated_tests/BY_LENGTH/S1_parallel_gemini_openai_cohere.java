package humaneval;

import humaneval.correct.BY_LENGTH;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class BY_LENGTHTest {
    @Test
        public void test_gemini_0() {
            ArrayList<Integer> input = new ArrayList<>(Arrays.asList(2, 1, 1, 4, 5, 8, 2, 3));
            ArrayList<String> expected = new ArrayList<>(Arrays.asList("Eight", "Five", "Four", "Three", "Two", "Two", "One", "One"));
            ArrayList<String> actual = BY_LENGTH.by_length(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_1() {
            ArrayList<Integer> input = new ArrayList<>();
            ArrayList<String> expected = new ArrayList<>();
            ArrayList<String> actual = BY_LENGTH.by_length(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_2() {
            // arr = [1, -1, 55] 
            // Note: The implementation sorts descending first, so -1, 1, 55 becomes 55, 1, -1
            // Then it filters numbers between 1 and 9 inclusive, leaving only 1 -> "One"
            ArrayList<Integer> input = new ArrayList<>(Arrays.asList(1, -1, 55));
            ArrayList<String> expected = new ArrayList<>(Arrays.asList("One"));
            ArrayList<String> actual = BY_LENGTH.by_length(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_3() {
            ArrayList<Integer> input = new ArrayList<>(Arrays.asList(3, 9, 1, 5));
            // Sorted ascending by default sort logic before reverse: 1, 3, 5, 9
            // Reversed: 9, 5, 3, 1
            // Mapped: "Nine", "Five", "Three", "One"
            ArrayList<String> expected = new ArrayList<>(Arrays.asList("Nine", "Five", "Three", "One"));
            ArrayList<String> actual = BY_LENGTH.by_length(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_4() {
            ArrayList<Integer> input = new ArrayList<>(Arrays.asList(0, 10, 100, -5));
            ArrayList<String> expected = new ArrayList<>();
            ArrayList<String> actual = BY_LENGTH.by_length(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_5() {
            // Boundaries are 1 and 9 inclusive. 0 and 10 should be ignored.
            ArrayList<Integer> input = new ArrayList<>(Arrays.asList(0, 1, 9, 10));
            // Sorted desc: 10, 9, 1, 0
            // Filtered (1 to 9): 9, 1
            // Mapped: "Nine", "One"
            ArrayList<String> expected = new ArrayList<>(Arrays.asList("Nine", "One"));
            ArrayList<String> actual = BY_LENGTH.by_length(input);
            assertEquals(expected, actual);
        }

    @Test
        void test_openai_0() {
            ArrayList<Integer> input = new ArrayList<>(Arrays.asList(2, 1, 1, 4, 5, 8, 2, 3));
    
            assertEquals(
                    Arrays.asList("Eight", "Five", "Four", "Three", "Two", "Two", "One", "One"),
                    BY_LENGTH.by_length(input)
            );
        }

    @Test
        void test_openai_1() {
            ArrayList<Integer> input = new ArrayList<>(Arrays.asList(1, 9));
    
            assertEquals(Arrays.asList("Nine", "One"), BY_LENGTH.by_length(input));
        }

    @Test
        void test_openai_2() {
            ArrayList<Integer> input = new ArrayList<>(Arrays.asList(1, -1, 55, 0, 10, 9));
    
            assertEquals(Arrays.asList("Nine", "One"), BY_LENGTH.by_length(input));
        }

    @Test
        void test_openai_3() {
            ArrayList<Integer> input = new ArrayList<>(Arrays.asList(3, 3, 2, 2, 2));
    
            assertEquals(
                    Arrays.asList("Three", "Three", "Two", "Two", "Two"),
                    BY_LENGTH.by_length(input)
            );
        }

    @Test
        void test_openai_4() {
            assertEquals(Collections.emptyList(), BY_LENGTH.by_length(new ArrayList<>()));
        }

    @Test
        void test_openai_5() {
            ArrayList<Integer> input = new ArrayList<>(Arrays.asList(-5, 0, 10, 55));
    
            assertEquals(Collections.emptyList(), BY_LENGTH.by_length(input));
        }

    @Test
        void test_openai_6() {
            ArrayList<Integer> input = new ArrayList<>(Arrays.asList(9, 8, 7, 6, 5, 4, 3, 2, 1));
    
            assertEquals(
                    Arrays.asList("Nine", "Eight", "Seven", "Six", "Five", "Four", "Three", "Two", "One"),
                    BY_LENGTH.by_length(input)
            );
        }

    @Test
        void test_openai_7() {
            assertThrows(NullPointerException.class, () -> BY_LENGTH.by_length(null));
        }
}
