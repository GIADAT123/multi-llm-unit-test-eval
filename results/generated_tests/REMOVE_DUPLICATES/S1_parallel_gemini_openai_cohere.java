package humaneval;

import humaneval.correct.REMOVE_DUPLICATES;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class REMOVE_DUPLICATESTest {
    @Test
        public void test_gemini_0() {
            List<Integer> input = Collections.emptyList();
            List<Integer> result = REMOVE_DUPLICATES.remove_duplicates(input);
            assertNotNull(result);
            assertTrue(result.isEmpty());
        }

    @Test
        public void test_gemini_1() {
            List<Integer> input = Arrays.asList(1, 2, 3, 4, 5);
            List<Integer> expected = Arrays.asList(1, 2, 3, 4, 5);
            List<Integer> result = REMOVE_DUPLICATES.remove_duplicates(input);
            assertEquals(expected, result);
        }

    @Test
        public void test_gemini_2() {
            List<Integer> input = Arrays.asList(1, 1, 2, 2, 3, 3);
            List<Integer> expected = Collections.emptyList();
            List<Integer> result = REMOVE_DUPLICATES.remove_duplicates(input);
            assertEquals(expected, result);
        }

    @Test
        public void test_gemini_3() {
            List<Integer> input = Arrays.asList(1, 2, 3, 2, 4, 1, 5);
            // Frequency check: 
            // 1 appears twice -> removed
            // 2 appears twice -> removed
            // 3 appears once -> kept
            // 4 appears once -> kept
            // 5 appears once -> kept
            List<Integer> expected = Arrays.asList(3, 4, 5);
            List<Integer> result = REMOVE_DUPLICATES.remove_duplicates(input);
            assertEquals(expected, result);
        }

    @Test
        public void test_gemini_4() {
            List<Integer> input = Arrays.asList(-1, -2, -1, 0, 0, 5);
            // Frequency check:
            // -1 appears twice -> removed
            // -2 appears once -> kept
            // 0 appears twice -> removed
            // 5 appears once -> kept
            List<Integer> expected = Arrays.asList(-2, 5);
            List<Integer> result = REMOVE_DUPLICATES.remove_duplicates(input);
            assertEquals(expected, result);
        }

    @Test
        public void test_gemini_5() {
            List<Integer> input = Collections.singletonList(42);
            List<Integer> expected = Collections.singletonList(42);
            List<Integer> result = REMOVE_DUPLICATES.remove_duplicates(input);
            assertEquals(expected, result);
        }

    @Test
        void test_openai_0() {
            List<Integer> input = Arrays.asList(4, 2, 4, 7, 2, 9);
    
            assertEquals(Arrays.asList(7, 9), REMOVE_DUPLICATES.remove_duplicates(input));
        }

    @Test
        void test_openai_1() {
            List<Integer> input = Arrays.asList(3, -1, 0, 8);
    
            assertEquals(input, REMOVE_DUPLICATES.remove_duplicates(input));
        }

    @Test
        void test_openai_2() {
            List<Integer> input = Arrays.asList(5, 5, 5, -2, -2, 6);
    
            assertEquals(Collections.singletonList(6), REMOVE_DUPLICATES.remove_duplicates(input));
        }

    @Test
        void test_openai_3() {
            assertTrue(REMOVE_DUPLICATES.remove_duplicates(Collections.emptyList()).isEmpty());
        }

    @Test
        void test_openai_4() {
            assertEquals(Collections.singletonList(-7),
                    REMOVE_DUPLICATES.remove_duplicates(Collections.singletonList(-7)));
        }

    @Test
        void test_openai_5() {
            List<Integer> input = Arrays.asList(null, 1, null, 2);
    
            assertEquals(Arrays.asList(1, 2), REMOVE_DUPLICATES.remove_duplicates(input));
        }

    @Test
        void test_openai_6() {
            List<Integer> input = Arrays.asList(
                    Integer.MIN_VALUE, -1, Integer.MAX_VALUE, Integer.MIN_VALUE, 0
            );
    
            assertEquals(Arrays.asList(-1, Integer.MAX_VALUE, 0),
                    REMOVE_DUPLICATES.remove_duplicates(input));
        }

    @Test
        void test_openai_7() {
            List<Integer> input = Arrays.asList(1, 2, 1);
            List<Integer> original = Arrays.asList(1, 2, 1);
    
            REMOVE_DUPLICATES.remove_duplicates(input);
    
            assertEquals(original, input);
        }

    @Test
        void test_openai_8() {
            assertThrows(NullPointerException.class,
                    () -> REMOVE_DUPLICATES.remove_duplicates(null));
        }
}
