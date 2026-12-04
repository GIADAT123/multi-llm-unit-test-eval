package humaneval;

import humaneval.correct.COUNT_NUMS;
import java.util.ArrayList;
import java.util.Arrays;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class COUNT_NUMSTest {
    @Test
        public void test_gemini_0() {
            ArrayList<Integer> arr = new ArrayList<>();
            assertEquals(0, COUNT_NUMS.count_nums(arr));
        }

    @Test
        public void test_gemini_1() {
            // 123 -> sum = 1 + 2 + 3 = 6 (> 0) -> count++
            // 5 -> sum = 5 (> 0) -> count++
            ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(123, 5));
            assertEquals(2, COUNT_NUMS.count_nums(arr));
        }

    @Test
        public void test_gemini_2() {
            // 0 -> sum = 0 (not > 0) -> count does not increase
            ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(0));
            assertEquals(0, COUNT_NUMS.count_nums(arr));
        }

    @Test
        public void test_gemini_3() {
            // -12:
            // neg = true, num becomes 12
            // i = 0: sum -= ('1' - '0') -> sum = -1
            // i = 1: sum += ('2' - '0') -> sum = -1 + 2 = 1
            // final sum = 1 (> 0) -> count++
            //
            // -11:
            // neg = true, num becomes 11
            // i = 0: sum -= ('1' - '0') -> sum = -1
            // i = 1: sum += ('1' - '0') -> sum = -1 + 1 = 0
            // final sum = 0 (not > 0) -> count does not increase
            ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(-12, -11));
            assertEquals(1, COUNT_NUMS.count_nums(arr));
        }

    @Test
        public void test_gemini_4() {
            // 10 -> 1 + 0 = 1 (> 0) -> count++
            // -10 -> neg = true, num = 10, i=0: sum -= 1 (-1), i=1: sum += 0 (-1) -> not > 0
            // 100 -> 1 + 0 + 0 = 1 (> 0) -> count++
            // -123 -> neg = true, num = 123, i=0: -1, i=1: +2 (+1), i=2: +3 (+4) -> 4 (> 0) -> count++
            ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(10, -10, 100, -123));
            assertEquals(3, COUNT_NUMS.count_nums(arr));
        }

    @Test
        void test_openai_1() {
            assertEquals(2, COUNT_NUMS.count_nums(
                    new ArrayList<>(Arrays.asList(-1, -12, -20, -101, 5))));
        }

    @Test
        void test_openai_2() {
            assertEquals(1, COUNT_NUMS.count_nums(
                    new ArrayList<>(Arrays.asList(0, 1, -1))));
        }

    @Test
        void test_openai_3() {
            assertEquals(2, COUNT_NUMS.count_nums(
                    new ArrayList<>(Arrays.asList(
                            Integer.MIN_VALUE, Integer.MAX_VALUE))));
        }

    @Test
        void test_openai_4() {
            assertEquals(0, COUNT_NUMS.count_nums(new ArrayList<>()));
        }

    @Test
        void test_openai_6() {
            assertThrows(NullPointerException.class,
                    () -> COUNT_NUMS.count_nums(null));
        }
}
