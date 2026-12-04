package humaneval;

import humaneval.correct.SORT_ARRAY_BINARY;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SORT_ARRAY_BINARYTest {
    @Test
        public void test_gemini_0() {
            assertEquals(0, SORT_ARRAY_BINARY.number_ones(0));
            assertEquals(1, SORT_ARRAY_BINARY.number_ones(1)); // 1
            assertEquals(1, SORT_ARRAY_BINARY.number_ones(2)); // 10
            assertEquals(2, SORT_ARRAY_BINARY.number_ones(3)); // 11
            assertEquals(1, SORT_ARRAY_BINARY.number_ones(4)); // 100
            assertEquals(2, SORT_ARRAY_BINARY.number_ones(5)); // 101
        }

    @Test
        public void test_gemini_1() {
            // According to number_ones: if(n < 0) n *= -1;
            assertEquals(1, SORT_ARRAY_BINARY.number_ones(-1)); // abs(-1) = 1 -> 1 one
            assertEquals(1, SORT_ARRAY_BINARY.number_ones(-2)); // abs(-2) = 2 -> 1 one
            assertEquals(2, SORT_ARRAY_BINARY.number_ones(-3)); // abs(-3) = 3 -> 2 ones
        }

    @Test
        public void test_gemini_4() {
            // 3 and 5 both have 2 ones (3 -> 11, 5 -> 101). Decimal sorting should put 3 before 5.
            // 1 and 2 both have 1 one (1 -> 1, 2 -> 10). Decimal sorting should put 1 before 2.
            ArrayList<Integer> input = new ArrayList<>(Arrays.asList(5, 3, 2, 1));
            ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(1, 2, 3, 5));
            ArrayList<Integer> result = SORT_ARRAY_BINARY.sort_array_binary(input);
            assertEquals(expected, result);
        }

    @Test
        public void test_gemini_5() {
            ArrayList<Integer> input = new ArrayList<>();
            ArrayList<Integer> expected = new ArrayList<>();
            ArrayList<Integer> result = SORT_ARRAY_BINARY.sort_array_binary(input);
            assertEquals(expected, result);
        }

    @Test
        public void test_gemini_6() {
            ArrayList<Integer> input = new ArrayList<>(Arrays.asList(42));
            ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(42));
            ArrayList<Integer> result = SORT_ARRAY_BINARY.sort_array_binary(input);
            assertEquals(expected, result);
        }

    @Test
        void test_openai_0() {
            ArrayList<Integer> input = new ArrayList<>(Arrays.asList(1, 5, 2, 3, 4));
    
            ArrayList<Integer> result = SORT_ARRAY_BINARY.sort_array_binary(input);
    
            assertEquals(Arrays.asList(1, 2, 4, 3, 5), result);
            assertSame(input, result);
        }

    @Test
        void test_openai_1() {
            ArrayList<Integer> input = new ArrayList<>(Arrays.asList(1, 0, 2, 3, 4));
    
            assertEquals(Arrays.asList(0, 1, 2, 4, 3),
                    SORT_ARRAY_BINARY.sort_array_binary(input));
        }

    @Test
        void test_openai_2() {
            ArrayList<Integer> input = new ArrayList<>(Arrays.asList(12, 3, 10, 5, 6, 9));
    
            assertEquals(Arrays.asList(3, 5, 6, 9, 10, 12),
                    SORT_ARRAY_BINARY.sort_array_binary(input));
        }

    @Test
        void test_openai_3() {
            ArrayList<Integer> duplicates = new ArrayList<>(Arrays.asList(3, 1, 3, 0, 1));
    
            assertEquals(Arrays.asList(0, 1, 1, 3, 3),
                    SORT_ARRAY_BINARY.sort_array_binary(duplicates));
            assertEquals(Collections.singletonList(7),
                    SORT_ARRAY_BINARY.sort_array_binary(new ArrayList<>(Collections.singletonList(7))));
        }

    @Test
        void test_openai_4() {
            ArrayList<Integer> input = new ArrayList<>();
    
            assertSame(input, SORT_ARRAY_BINARY.sort_array_binary(input));
            assertTrue(input.isEmpty());
        }

    @Test
        void test_openai_5() {
            assertEquals(0, SORT_ARRAY_BINARY.number_ones(0));
            assertEquals(1, SORT_ARRAY_BINARY.number_ones(1));
            assertEquals(1, SORT_ARRAY_BINARY.number_ones(1 << 30));
            assertEquals(31, SORT_ARRAY_BINARY.number_ones(Integer.MAX_VALUE));
        }

    @Test
        void test_openai_6() {
            ArrayList<Integer> input = new ArrayList<>(Arrays.asList(
                    Integer.MAX_VALUE, 1 << 30, 0, 1, 3
            ));
    
            assertEquals(Arrays.asList(0, 1, 1 << 30, 3, Integer.MAX_VALUE),
                    SORT_ARRAY_BINARY.sort_array_binary(input));
        }

    @Test
        void test_openai_7() {
            assertEquals(1, SORT_ARRAY_BINARY.number_ones(-1));
            assertEquals(2, SORT_ARRAY_BINARY.number_ones(-3));
            assertEquals(3, SORT_ARRAY_BINARY.number_ones(-7));
    
            ArrayList<Integer> input = new ArrayList<>(Arrays.asList(-2, -3, -4, -5, -6));
            assertEquals(Arrays.asList(-4, -2, -6, -5, -3),
                    SORT_ARRAY_BINARY.sort_array_binary(input));
        }

    @Test
        void test_openai_8() {
            assertThrows(NullPointerException.class,
                    () -> SORT_ARRAY_BINARY.sort_array_binary(null));
        }
}
