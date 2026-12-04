package humaneval;

import humaneval.correct.FRUIT_DISTRIBUTION;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FRUIT_DISTRIBUTIONTest {
    @Test
        public void test_gemini_0() {
            String input = "5 apples and 6 oranges";
            int totalFruits = 19;
            int expected = 8; // 19 - 5 - 6 = 8
            assertEquals(expected, FRUIT_DISTRIBUTION.fruit_distribution(input, totalFruits));
        }

    @Test
        public void test_gemini_1() {
            String input = "0 apples and 1 oranges";
            int totalFruits = 3;
            int expected = 2; // 3 - 0 - 1 = 2
            assertEquals(expected, FRUIT_DISTRIBUTION.fruit_distribution(input, totalFruits));
        }

    @Test
        public void test_gemini_2() {
            String input = "2 apples and 3 oranges";
            int totalFruits = 100;
            int expected = 95; // 100 - 2 - 3 = 95
            assertEquals(expected, FRUIT_DISTRIBUTION.fruit_distribution(input, totalFruits));
        }

    @Test
        public void test_gemini_3() {
            String input = "100 apples and 1 oranges";
            int totalFruits = 120;
            int expected = 19; // 120 - 100 - 1 = 19
            assertEquals(expected, FRUIT_DISTRIBUTION.fruit_distribution(input, totalFruits));
        }

    @Test
        public void test_gemini_4() {
            String input = "0 apples and 0 oranges";
            int totalFruits = 0;
            int expected = 0;
            assertEquals(expected, FRUIT_DISTRIBUTION.fruit_distribution(input, totalFruits));
        }

    @Test
        public void test_gemini_5() {
            // If the string contains no parseable integers, result should equal totalFruits
            String input = "no fruits mentioned";
            int totalFruits = 10;
            int expected = 10;
            assertEquals(expected, FRUIT_DISTRIBUTION.fruit_distribution(input, totalFruits));
        }

    @Test
        public void test_gemini_6() {
            // According to the logic, if apples + oranges > total, it can return a negative number
            String input = "10 apples and 10 oranges";
            int totalFruits = 5;
            int expected = -15; // 5 - 10 - 10 = -15
            assertEquals(expected, FRUIT_DISTRIBUTION.fruit_distribution(input, totalFruits));
        }

    @Test
        void test_openai_0() {
            assertEquals(8, FRUIT_DISTRIBUTION.fruit_distribution("5 apples and 6 oranges", 19));
            assertEquals(2, FRUIT_DISTRIBUTION.fruit_distribution("0 apples and 1 oranges", 3));
            assertEquals(95, FRUIT_DISTRIBUTION.fruit_distribution("2 apples and 3 oranges", 100));
            assertEquals(19, FRUIT_DISTRIBUTION.fruit_distribution("100 apples and 1 oranges", 120));
        }

    @Test
        void test_openai_2() {
            assertEquals(10, FRUIT_DISTRIBUTION.fruit_distribution("-2 apples and 3 oranges", 11));
            assertEquals(7, FRUIT_DISTRIBUTION.fruit_distribution("2 apples and -3 oranges", 6));
            assertEquals(-6, FRUIT_DISTRIBUTION.fruit_distribution("2 apples and 3 oranges", -1));
        }

    @Test
        void test_openai_3() {
            assertEquals(12, FRUIT_DISTRIBUTION.fruit_distribution("", 12));
        }

    @Test
        void test_openai_4() {
            assertEquals(7, FRUIT_DISTRIBUTION.fruit_distribution("10 apples, 2 oranges", 19));
            assertEquals(5, FRUIT_DISTRIBUTION.fruit_distribution("3 apples and 2 oranges plus 4", 14));
        }

    @Test
        void test_openai_5() {
            assertThrows(NullPointerException.class,
                    () -> FRUIT_DISTRIBUTION.fruit_distribution(null, 10));
        }

    @Test
        void test_cohere_0() {
            assertEquals(8, FRUIT_DISTRIBUTION.fruit_distribution("5 apples and 6 oranges", 19));
        }

    @Test
        void test_cohere_1() {
            assertEquals(2, FRUIT_DISTRIBUTION.fruit_distribution("0 apples and 1 oranges", 3));
        }

    @Test
        void test_cohere_2() {
            assertEquals(95, FRUIT_DISTRIBUTION.fruit_distribution("2 apples and 3 oranges", 100));
        }

    @Test
        void test_cohere_3() {
            assertEquals(19, FRUIT_DISTRIBUTION.fruit_distribution("100 apples and 1 oranges", 120));
        }

    @Test
        void test_cohere_4() {
            assertEquals(0, FRUIT_DISTRIBUTION.fruit_distribution("10 apples and 10 oranges", 20));
        }

    @Test
        void test_cohere_5() {
            assertEquals(1, FRUIT_DISTRIBUTION.fruit_distribution("1 apple and 1 orange", 3));
        }

    @Test
        void test_cohere_7() {
            assertEquals(0, FRUIT_DISTRIBUTION.fruit_distribution("", 0));
        }
}
